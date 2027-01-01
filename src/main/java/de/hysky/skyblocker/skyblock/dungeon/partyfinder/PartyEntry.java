package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.blaze3d.platform.InputConstants;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.dungeon.DungeonClass;

public class PartyEntry extends ContainerObjectSelectionList.Entry<PartyEntry> {
	private static final Identifier PARTY_CARD_TEXTURE = SkyblockerMod.id("textures/gui/party_card.png");
	private static final Identifier PARTY_CARD_TEXTURE_HOVER = SkyblockerMod.id("textures/gui/party_card_hover.png");
	private static final Map<String, ResolvableProfile> SKULL_CACHE = new Object2ObjectOpenHashMap<>();
	private static final int CARD_WIDTH = 336;
	private static final int CARD_HEIGHT = 64;
	private static final int MASTER_MODE_TEXT_COLOR = 0xFFAA0000;
	private static final int LOCKED_OVERLAY_COLOR = 0x90000000;
	private static final int UNMET_REQUIREMENT_TEXT_COLOR = 0xFFFFAA00;
	private static final int CLASS_TAKEN_OVERLAY_COLOR = 0xA0200038;
	private static final int CLASS_TAKEN_TEXT_COLOR = 0xFFC77DFF;
	private static final Pattern NUMBERS_PATTERN = Pattern.compile("\\d+$");
	private static final Pattern LOCK_REASON_PATTERN = Pattern.compile("Requires (?:Catacombs Level|a Class at Level) \\d+!|Complete previous floor first!|You must complete .+");

	public static final Component JOIN_TEXT = Component.translatable("skyblocker.partyFinder.join");
	protected final PartyFinderScreen screen;
	protected final int slotID;

	Player partyLeader;
	String floor = "???";
	String dungeon = "???";
	/**
	 * {@code null} if this isn't a real party or the floor is unknown.
	 */
	@Nullable DungeonFloor dungeonFloor = null;
	String note = "";
	PropertyMap floorSkullProperties = PropertyMap.EMPTY;
	Identifier partyLeaderSkin = DefaultPlayerSkin.getDefaultTexture();
	Player[] partyMembers = new Player[4];

	int minClassLevel = -1;
	int minCatacombsLevel = -1;

	public boolean isLocked() {
		return isLocked;
	}

	boolean isLocked = false;
	Component lockReason = Component.empty();
	private DungeonClass takenClass = DungeonClass.UNKNOWN;
	private @Nullable Component unmetRequirement = null;
	private @Nullable CompletableFuture<Void> requirementCheck = null;

	/**
	 * @return whether the class of the player is already in this party. The party can still be joined.
	 */
	public boolean isClassTaken() {
		return takenClass != DungeonClass.UNKNOWN;
	}

	/**
	 * Marks this party if it already has a player with the given class.
	 * Parties which can't be joined are left alone because their lock reason is more important.
	 *
	 * @param ownClass the class the player has selected, {@link DungeonClass#UNKNOWN} never marks the party
	 */
	void markIfClassTaken(DungeonClass ownClass) {
		if (isLocked) return;
		if (getPlayers().anyMatch(player -> player.dungeonClass == ownClass)) takenClass = ownClass;
	}

	/**
	 * @return the leader and members, nobody if this isn't a real party such as {@link NoParties}
	 */
	private Stream<Player> getPlayers() {
		return Stream.concat(Stream.of(partyMembers), Stream.ofNullable(partyLeader)).filter(Objects::nonNull);
	}

	/**
	 * @return whether a player is known to not meet the requirements from the config. The party can still be joined.
	 */
	public boolean hasUnmetRequirement() {
		return unmetRequirement != null;
	}

	boolean isCheckingRequirements() {
		return requirementCheck != null && !requirementCheck.isDone();
	}

	/**
	 * Loads the stats of all players and compares them with the requirements. Does nothing if this was already done.
	 * Parties which are already below the others are skipped to save requests.
	 */
	void checkRequirements() {
		DungeonFloor floor = dungeonFloor;
		if (requirementCheck != null || slotID == -1 || isLocked || isClassTaken() || floor == null) return;
		requirementCheck = CompletableFuture.allOf(getPlayers()
				.map(player -> player.uuid
						.thenCompose(uuid -> uuid.map(id -> DungeonStats.load(id, DungeonStats.CACHE_TIME)).orElseGet(() -> CompletableFuture.completedFuture(Optional.empty())))
						.thenAcceptAsync(stats -> {
							// Unknown stats don't count as an unmet requirement
							if (stats.isEmpty() || unmetRequirement != null) return;
							DungeonStats.UnmetRequirement unmet = stats.get().getUnmetRequirement(player.name.getString(), floor, SkyblockerConfigManager.get().dungeons.partyRequirements);
							if (unmet != null) unmetRequirement = unmet.message();
						}, Minecraft.getInstance()))
				.toArray(CompletableFuture[]::new));
	}

	/**
	 * @param line a line of the lore of a party
	 * @return whether the line tells why the player can't join. Unknown reasons are recognized by their red color.
	 */
	static boolean isLockReason(Component line) {
		String text = ChatFormatting.stripFormatting(line.getString());
		// Members start with a space
		if (text.startsWith(" ")) return false;
		if (LOCK_REASON_PATTERN.matcher(text).matches()) return true;
		// The color can be set for the whole line or only for its parts
		return line.visit((style, part) -> part.isBlank() ? Optional.<Boolean>empty() : Optional.of(TextColor.RED.equals(style.getColor())), Style.EMPTY).orElse(false);
	}

	/**
	 * @return whether both parties are for the same floor and mode
	 */
	boolean isSameFloor(PartyEntry other) {
		return floor.equals(other.floor) && dungeon.equals(other.dungeon);
	}


	public PartyEntry(Component title, List<Component> tooltips, PartyFinderScreen screen, int slotID) {
		this.screen = screen;
		this.slotID = slotID;

		Arrays.fill(partyMembers, null);
		if (tooltips.isEmpty()) return;
		//System.out.println(tooltips);

		Minecraft client = Minecraft.getInstance();
		String partyHost = title.getString().split("'s")[0];

		int membersIndex = -1;
		for (int i = 0; i < tooltips.size(); i++) {
			Component text = tooltips.get(i);
			String tooltipText = ChatFormatting.stripFormatting(text.getString());
			assert tooltipText != null;
			String lowerCase = tooltipText.toLowerCase(Locale.ENGLISH);
			//System.out.println("TOOLTIP"+i);
			//System.out.println(text.getSiblings());

			if (lowerCase.contains("members:") && membersIndex == -1) {
				membersIndex = i + 1;
			} else if (lowerCase.contains("class level")) {
				Matcher matcher = NUMBERS_PATTERN.matcher(lowerCase);
				if (matcher.find()) minClassLevel = Integer.parseInt(matcher.group());
			} else if (lowerCase.contains("dungeon level")) {
				Matcher matcher = NUMBERS_PATTERN.matcher(lowerCase);
				if (matcher.find()) minCatacombsLevel = Integer.parseInt(matcher.group());
			} else if (lowerCase.contains("floor:")) {
				floor = tooltipText.split(":")[1].trim();
				if (dungeon.equals("???")) continue;
				if (PartyFinderScreen.floorIconsMaster == null || PartyFinderScreen.floorIconsNormal == null) continue;
				if (dungeon.contains("Master Mode")) {
					try {
						floorSkullProperties = PartyFinderScreen.floorIconsMaster.getOrDefault(floor.toLowerCase(Locale.ENGLISH), PropertyMap.EMPTY);
					} catch (Exception e) {
						throw new RuntimeException(e);
					}
				} else {
					try {
						floorSkullProperties = PartyFinderScreen.floorIconsNormal.getOrDefault(floor.toLowerCase(Locale.ENGLISH), PropertyMap.EMPTY);
					} catch (Exception e) {
						throw new RuntimeException(e);
					}
				}

			} else if (lowerCase.contains("dungeon:")) {
				dungeon = tooltipText.split(":")[1].trim();
			} else if (isLockReason(text)) {
				isLocked = true;
				lockReason = text;
			} else if (lowerCase.contains("note:")) {
				String[] split = tooltipText.split(":", 2);
				if (split.length == 2) {
					note = split[1].trim();
				} else {
					note = "???";
				}
			}
		}

		dungeonFloor = DungeonFloor.parse(dungeon, floor);

		if (membersIndex != -1) {
			for (int i = membersIndex, j = 0; i < membersIndex + 5; i++, j++) {
				if (i >= tooltips.size()) continue;

				Component text = tooltips.get(i);
				String memberText = text.getString();
				if (!memberText.startsWith(" ")) continue; // Member thingamajigs start with a space

				String[] parts = memberText.split(":", 2);
				if (parts.length != 2) continue;
				String playerNameTrim = parts[0].trim();

				if (playerNameTrim.equals("Empty")) continue; // Don't care about these idiots lol

				List<Component> siblings = text.getSiblings();
				Style nameStyle = !siblings.isEmpty() ? siblings.getFirst().getStyle() : text.getStyle();
				Component playerName = Component.literal(playerNameTrim).setStyle(nameStyle);
				String className = parts[1].trim().split(" ")[0];
				int classLevel = -1;
				Matcher matcher = Pattern.compile("\\((\\d+)\\)").matcher(parts[1]);
				if (matcher.find()) classLevel = Integer.parseInt(matcher.group(1));
				Player player = new Player(playerName, DungeonClass.from(className), classLevel);

				player.uuid = client.playerSkinRenderCache().lookup(ResolvableProfile.createUnresolved(playerNameTrim)).thenApply(
						gameProfile -> gameProfile.map(entry -> {
							player.skinTexture = entry.playerSkin().body().texturePath();
							return entry.gameProfile().id();
						}));

				if (playerNameTrim.equals(partyHost)) {
					partyLeader = player;
					j--;
				} else if (j > 3) {
					partyLeader = player;
				} else partyMembers[j] = player;
			}
		}

		if (partyLeader == null) {
			for (int i = partyMembers.length - 1; i >= 0; i--) {
				if (partyMembers[i] != null) {
					partyLeader = partyMembers[i];
					partyMembers[i] = null;
					break;
				}
			}
		}
		if (partyLeader == null) {
			partyLeader = new Player(Component.literal("Error"), DungeonClass.UNKNOWN, -1);
		}

		client.playerSkinRenderCache().lookup(ResolvableProfile.createUnresolved(partyLeader.name.getString())).thenAccept(
				gameProfile -> gameProfile.ifPresent(entry -> partyLeaderSkin = entry.playerSkin().body().texturePath()));
	}

	@Override
	public List<? extends NarratableEntry> narratables() {
		return List.of();
	}

	@Override
	public List<? extends GuiEventListener> children() {
		return List.of();
	}

	@Override
	public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float a) {
		int x = this.getX();
		int y = this.getY();
		Matrix3x2fStack matrices = graphics.pose();
		matrices.pushMatrix();
		matrices.translate(x, y);

		Font textRenderer = Minecraft.getInstance().font;
		if (hovered && !isLocked) {
			graphics.blit(RenderPipelines.GUI_TEXTURED, PARTY_CARD_TEXTURE_HOVER, 0, 0, 0, 0, 336, 64, 336, 64);
			if (!(this instanceof YourParty)) graphics.text(textRenderer, JOIN_TEXT, 148, 6, CommonColors.WHITE, false);
		} else graphics.blit(RenderPipelines.GUI_TEXTURED, PARTY_CARD_TEXTURE, 0, 0, 0, 0, 336, 64, 336, 64);
		int mouseXLocal = mouseX - x;
		int mouseYLocal = mouseY - y;

		partyLeader.extractText(graphics, textRenderer, 18, 6);
		// The overlay isn't shown when hovered
		if (hovered && !isLocked && unmetRequirement != null) graphics.setTooltipForNextFrame(textRenderer, unmetRequirement, mouseX, mouseY);

		if (PartyFinderScreen.DEBUG) {
			graphics.text(textRenderer, String.valueOf(slotID), 166, 6, CommonColors.WHITE, true);
			if (hovered) {
				graphics.text(textRenderer, "H", 160, 6, CommonColors.WHITE, true);
			}
		}
		PlayerFaceExtractor.extractRenderState(graphics, partyLeaderSkin, 6, 6, 8, true, false, -1);
		for (int i = 0; i < partyMembers.length; i++) {
			Player partyMember = partyMembers[i];
			if (partyMember == null) continue;
			partyMember.extractText(graphics, textRenderer, 17 + 136 * (i % 2), 24 + 14 * (i / 2));
			PlayerFaceExtractor.extractRenderState(graphics, partyMember.skinTexture, 6 + 136 * (i % 2), 24 + 14 * (i / 2), 8, true, false, -1);
		}

		if (minClassLevel > 0) {
			graphics.text(textRenderer, Component.nullToEmpty("Class " + minClassLevel), 278, 25, CommonColors.WHITE);
			if (!isLocked && hovered && mouseXLocal >= 276 && mouseXLocal <= 331 && mouseYLocal >= 22 && mouseYLocal <= 35) {
				graphics.setTooltipForNextFrame(textRenderer, Component.translatable("skyblocker.partyFinder.partyCard.minClassLevel", minClassLevel), mouseX, mouseY);
			}
		}

		if (minCatacombsLevel > 0) {
			graphics.text(textRenderer, Component.nullToEmpty("Cata " + minCatacombsLevel), 278, 43, CommonColors.WHITE);
			if (!isLocked && hovered && mouseXLocal >= 276 && mouseXLocal <= 331 && mouseYLocal >= 40 && mouseYLocal <= 53) {
				graphics.setTooltipForNextFrame(textRenderer, Component.translatable("skyblocker.partyFinder.partyCard.minDungeonLevel", minCatacombsLevel), mouseX, mouseY);
			}
		}
		ItemStack stack = new ItemStack(Items.PLAYER_HEAD);
		stack.set(DataComponents.PROFILE, SKULL_CACHE.computeIfAbsent("SkyblockerCustomPFSkull" + dungeon + floor, name -> ResolvableProfile.createResolved(new GameProfile(UUID.randomUUID(), name, floorSkullProperties))));
		graphics.item(stack, 317, 3);

		// Hypixel uses the same floor names in both modes
		boolean masterMode = dungeonFloor != null && dungeonFloor.masterMode();
		String floorText = masterMode ? dungeonFloor.toString() : floor;
		int textWidth = textRenderer.width(floorText);
		graphics.text(textRenderer, floorText, 314 - textWidth, 7, masterMode ? MASTER_MODE_TEXT_COLOR : 0xA0000000, false);

		graphics.text(textRenderer, note, 5, 52, CommonColors.WHITE, true);

		if (isLocked) {
			extractOverlay(graphics, textRenderer, lockReason, LOCKED_OVERLAY_COLOR, CommonColors.SOFT_RED);
		} else if (!hovered && unmetRequirement != null) { // These parties can still be joined, so they are shown normally when hovered
			extractOverlay(graphics, textRenderer, unmetRequirement, LOCKED_OVERLAY_COLOR, UNMET_REQUIREMENT_TEXT_COLOR);
		} else if (!hovered && isClassTaken()) {
			extractOverlay(graphics, textRenderer, Component.translatable("skyblocker.partyFinder.partyCard.classTaken", takenClass.displayName()), CLASS_TAKEN_OVERLAY_COLOR, CLASS_TAKEN_TEXT_COLOR);
		}

		matrices.popMatrix();

	}

	/**
	 * Darkens the party card and draws a message in the center.
	 */
	private void extractOverlay(GuiGraphicsExtractor graphics, Font textRenderer, Component message, int overlayColor, int textColor) {
		graphics.fill(0, 0, CARD_WIDTH, CARD_HEIGHT, overlayColor);
		Matrix3x2fStack matrices = graphics.pose();
		matrices.pushMatrix();
		matrices.translate((float) CARD_WIDTH / 2, (float) CARD_HEIGHT / 2);

		int messageWidth = textRenderer.width(message) + 6; // 3 px padding on both sides

		// The message can sometimes overlap with player names, so a background is drawn to keep it visible.
		graphics.fill(-messageWidth / 2, -2, messageWidth / 2, textRenderer.lineHeight, 0x7F000000); // Colors.BLACK with 1/2 alpha
		graphics.centeredText(textRenderer, message, 0, 0, textColor);

		matrices.popMatrix();
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		//System.out.println("To be clicked" + slotID);
		if (slotID == -1) {
			PartyFinderScreen.LOGGER.error("[Skyblocker] Slot ID is null for " + partyLeader.name.getString() + "'s party");
		}
		if (click.button() == InputConstants.MOUSE_BUTTON_LEFT && !screen.isWaitingForServer() && slotID != -1) {
			screen.clickAndWaitForServer(slotID);
			return true;
		}
		return super.mouseClicked(click, doubled);
	}

	public static class Player {
		public final Component name;
		public final DungeonClass dungeonClass;
		public final int classLevel;
		public Identifier skinTexture = DefaultPlayerSkin.getDefaultTexture();
		private CompletableFuture<Optional<UUID>> uuid = CompletableFuture.completedFuture(Optional.empty());

		Player(Component name, DungeonClass dungeonClass, int classLevel) {
			this.name = name;
			this.dungeonClass = dungeonClass;
			this.classLevel = classLevel;
		}

		/**
		 * Draws the name, class and class level in the color of the class.
		 */
		void extractText(GuiGraphicsExtractor graphics, Font textRenderer, int x, int y) {
			char classLetter = dungeonClass == DungeonClass.UNKNOWN ? '?' : dungeonClass.displayName().charAt(0);
			int color = dungeonClass == DungeonClass.UNKNOWN ? CommonColors.WHITE : dungeonClass.color();
			graphics.text(textRenderer, name.getString() + " " + classLetter + " " + classLevel, x, y, color, true);
		}
	}

	public static class NoParties extends PartyEntry {

		public NoParties() {
			super(Component.empty(), List.of(), null, -1);
		}

		@Override
		public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
			return false;
		}

		@Override
		public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float a) {
			Font textRenderer = Minecraft.getInstance().font;
			graphics.centeredText(textRenderer, Component.translatable("skyblocker.partyFinder.noParties"), this.getX() + this.getWidth() / 2, this.getY() + this.getHeight() / 2 - textRenderer.lineHeight / 2, CommonColors.WHITE);
		}
	}

	public static class YourParty extends PartyEntry {
		public static final Component DE_LIST_TEXT = Component.translatable("skyblocker.partyFinder.deList");
		public static final Component YOUR_PARTY_TEXT = Component.translatable("skyblocker.partyFinder.yourParty");

		public YourParty(Component title, List<Component> tooltips, PartyFinderScreen screen, int deListSlotId) {
			super(title, tooltips, screen, deListSlotId);
		}

		@Override
		public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float a) {
			super.extractContent(graphics, mouseX, mouseY, hovered, a);

			Matrix3x2fStack matrices = graphics.pose();
			matrices.pushMatrix();
			matrices.translate(this.getX(), this.getY());

			hovered = hovered & slotID != -1;

			Font textRenderer = Minecraft.getInstance().font;
			graphics.text(textRenderer, hovered ? DE_LIST_TEXT : YOUR_PARTY_TEXT, 148, 6, CommonColors.WHITE, false);

			matrices.popMatrix();
		}
	}
}
