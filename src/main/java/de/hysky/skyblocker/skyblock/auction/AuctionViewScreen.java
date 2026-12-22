package de.hysky.skyblocker.skyblock.auction;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import com.mojang.blaze3d.platform.InputConstants;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.PopupScreen;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.CommonColors;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.mixins.SlotGroupInvoker;
import de.hysky.skyblocker.utils.ContainerUtils;
import de.hysky.skyblocker.utils.ItemUtils;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.gui.AbstractCustomHypixelGUI;

public class AuctionViewScreen extends AbstractCustomHypixelGUI<AuctionHouseScreenHandler> {
	protected static final Identifier BACKGROUND_TEXTURE = SkyblockerMod.id("textures/gui/auctions_gui/view.png");

	public static final int BACK_BUTTON_SLOT = 49;

	LinearLayout verticalLayout = LinearLayout.vertical();

	public final boolean isBinAuction;
	private StringWidget priceWidget;
	private final Component clickToEditBidText = Component.translatable("skyblocker.fancyAuctionHouse.editBid").setStyle(Style.EMPTY.withUnderlined(true));

	private StringWidget infoTextWidget;
	public String minBid = "";

	private @Nullable BuyState buyState = null;
	private MutableComponent priceText = Component.literal("?");
	private Button buyButton;
	private StringWidget priceTextWidget;

	public AuctionViewScreen(AuctionHouseScreenHandler handler, Inventory inventory, Component title) {
		super(handler, inventory, title, 187);
		isBinAuction = this.getTitle().getString().toLowerCase(Locale.ENGLISH).contains("bin");
		titleLabelX = 5;
		titleLabelY = 4;
	}

	@Override
	protected void init() {
		super.init();
		verticalLayout = LinearLayout.vertical();
		verticalLayout.spacing(2).defaultCellSetting().alignHorizontallyCenter();
		priceTextWidget = new StringWidget(isBinAuction ? Component.translatable("skyblocker.fancyAuctionHouse.price") : Component.translatable("skyblocker.fancyAuctionHouse.newBid"), font).setMaxWidth(imageWidth - 10, StringWidget.TextOverflow.SCROLLING);
		verticalLayout.addChild(priceTextWidget);

		priceWidget = new StringWidget(Component.literal("?"), font).setMaxWidth(imageWidth - 10, StringWidget.TextOverflow.SCROLLING);
		priceWidget.active = true;
		verticalLayout.addChild(priceWidget);

		infoTextWidget = new StringWidget(Component.literal("Can't Afford"), font).setMaxWidth(imageWidth - 10, StringWidget.TextOverflow.SCROLLING);
		verticalLayout.addChild(infoTextWidget);

		buyButton = Button.builder(isBinAuction ? Component.translatable("skyblocker.fancyAuctionHouse.buy") : Component.translatable("skyblocker.fancyAuctionHouse.bid"), _ -> {
			if (buySlotID == -1) return;
			clickSlot(buySlotID);
		}).size(60, 15).build();
		verticalLayout.addChild(buyButton);
		verticalLayout.visitWidgets(this::addRenderableWidget);
		updateLayout();

		Button backButton = Button.builder(Component.literal("<"), _ -> this.clickSlot(BACK_BUTTON_SLOT))
				.pos(leftPos + imageWidth - 16, topPos + 4)
				.size(12, 12)
				.tooltip(Tooltip.create(Component.literal("or press ESC!")))
				.build();
		backButton.setTooltipDelay(Duration.ofSeconds(1));
		addRenderableWidget(backButton);
	}

	@Override
	protected void updateSlotWidgets() {
		super.updateSlotWidgets();
		// Currently doing the offset in the screen handler, leaving this here in case if we switch off using the screen handler.
		//ContainerUtils.tryOffsetSection(this, Slot.Section.INVENTORY, 0, 2);
		//ContainerUtils.tryOffsetSection(this, Slot.Section.HOTBAR, 0, 2);
		ContainerUtils.getGroupOpt(this, Slot.Section.CONTAINER).ifPresent(group -> {
			group.children().clear();
			((SlotGroupInvoker) (Object) group).invokeUpdateBounds();
		});
	}

	private void changeState(BuyState newState) {
		if (newState == buyState) return;
		buyState = newState;
		switch (buyState) {
			case CANT_AFFORD -> {
				infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.cantAfford").withColor(CommonColors.RED));
				buyButton.active = false;
			}
			case TOP_BID -> infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.alreadyTopBid").withColor(CommonColors.SOFT_YELLOW));
			case AFFORD -> {
				infoTextWidget.setMessage(Component.empty());
				buyButton.active = true;
				buyButton.setVisible(true);
			}
			case COLLECT_AUCTION -> {
				infoTextWidget.setMessage(changeProfile ? Component.translatable("skyblocker.fancyAuctionHouse.differentProfile") : wonAuction ? Component.empty() : Component.translatable("skyblocker.fancyAuctionHouse.didntWin"));
				//priceWidget.setMessage(Text.empty());
				priceWidget.active = false;

				if (changeProfile) {
					buyButton.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.changeProfile").setStyle(Style.EMPTY.withColor(ChatFormatting.AQUA)));
				} else if (wonAuction) {
					buyButton.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.collectAuction"));
				} else {
					buyButton.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.collectBid"));
				}
				buyButton.setWidth(font.width(buyButton.getMessage()) + 4);

				priceTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.auctionEnded"));
			}
			case CANCELLABLE_AUCTION -> {
				buyButton.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.cancelAuction").setStyle(Style.EMPTY.withColor(ChatFormatting.RED)));
				buyButton.setWidth(font.width(buyButton.getMessage()) + 4);

				buyButton.active = true;
				buyButton.setVisible(true);
			}
			case OWN_AUCTION -> {
				buyButton.setVisible(false);
				priceWidget.active = false;

				infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.yourAuction"));
			}
			case GRACE_PERIOD -> {
				buyButton.active = false;
				infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.canBuyIn", "Unknown"));
			}
		}
		updateLayout();
	}

	private void updateLayout() {
		verticalLayout.arrangeElements();
		FrameLayout.centerInRectangle(verticalLayout, leftPos, topPos + 36, imageWidth, 60);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		graphics.blit(GuiPipeline.TEXTURED, BACKGROUND_TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);

		if (isWaitingForServer) graphics.text(font, "Waiting...", 0, 0, CommonColors.WHITE, true);

		Matrix3x2fStack matrices = graphics.pose();

		matrices.pushMatrix();
		matrices.translate(leftPos + 77, topPos + 14);
		matrices.scale(1.375f, 1.375f);
		//matrices.translate(0, 0, 100f);
		ItemStack stack = menu.getSlot(13).getItem();
		graphics.item(stack, 0, 0);
		graphics.itemDecorations(font, stack, 0, 0);
		matrices.popMatrix();

		if (!isBinAuction && buyState != BuyState.COLLECT_AUCTION) {
			if (priceWidget.isMouseOver(graphics.mouseX(), graphics.mouseY()) && buyState != BuyState.CANT_AFFORD) {
				priceWidget.setMessage(clickToEditBidText);
			} else {
				priceWidget.setMessage(priceText);
			}
		}

		int mouseX = graphics.mouseX();
		int mouseY = graphics.mouseY();
		if (mouseX > this.leftPos + 75 && mouseX < this.leftPos + 75 + 26 && mouseY > this.topPos + 13 && mouseY < this.topPos + 13 + 26) {
			ItemStack itemStack = menu.getSlot(13).getItem();
			graphics.setTooltipForNextFrame(this.font, itemStack, mouseX, mouseY);
		}
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		if (!isBinAuction && priceWidget.isMouseOver(click.x(), click.y())) {
			clickSlot(31);
			return true;
		}
		return super.mouseClicked(click, doubled);
	}

	@SuppressWarnings("deprecation")
	@Override
	public void onSlotChange(AuctionHouseScreenHandler handler, int slotId, ItemStack stack) {
		if (stack.is(Items.STAINED_GLASS_PANE.black()) || slotId >= handler.getRowCount() * 9) return;
		if (slotId == 13) {
			if (buyState == BuyState.GRACE_PERIOD) {
				String line = ItemUtils.getLoreLineIf(stack, s -> s.trim().startsWith("Can buy in: "));
				if (line != null) {
					infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.canBuyIn", Component.literal(line.split(":")[1].trim()).withColor(TextColor.YELLOW)));
				} else {
					// Can buy it now.
					// hypixel for some reason does NOT change the button back to the item it should be because I guess it would be too nice >:(
					// so we have to deduce if the user can afford or not manually
					double price = 0;
					try {
						// I don't feel like storing the parsed price in a field...
						price = Double.parseDouble(priceText.getString().replace("coins", "").replace(",", "").trim());
					} catch (NumberFormatException _) {}
					if (price <= Utils.getPurse()) changeState(BuyState.AFFORD);
					else changeState(BuyState.CANT_AFFORD);

				}
			}
			return;
		}
		if (stack.is(Items.DYED_TERRACOTTA.red())) { // Red terracotta shows up when you can cancel it
			changeState(BuyState.CANCELLABLE_AUCTION);
			buySlotID = slotId;
		}
		if (priceParsed) return;
		if (stack.is(Items.POISONOUS_POTATO)) {
			changeState(BuyState.CANT_AFFORD);
			getPriceFromTooltip(ItemUtils.getLore(stack));
			buySlotID = slotId;
		} else if (stack.is(Items.GOLD_NUGGET)) {
			changeState(BuyState.AFFORD);
			getPriceFromTooltip(ItemUtils.getLore(stack));
			buySlotID = slotId;
		} else if (stack.is(Items.GOLD_BLOCK)) {
			changeState(BuyState.TOP_BID);
			getPriceFromTooltip(ItemUtils.getLore(stack));
			buySlotID = slotId;
		} else if (stack.is(Items.NAME_TAG)) {
			getPriceFromTooltip(ItemUtils.getLore(stack));
			changeProfile = true;
			buySlotID = slotId;
		} else if (stack.is(ItemTags.BEDS)) {
			// An item is in grace period for 20 seconds after the BIN auction started.
			changeState(BuyState.GRACE_PERIOD);
			getPriceFromTooltip(ItemUtils.getLore(stack));
			buySlotID = slotId;
		}
		String lowerCase = stack.getHoverName().getString().toLowerCase(Locale.ENGLISH);
		if (priceParsed && lowerCase.contains("collect auction")) {
			changeState(BuyState.COLLECT_AUCTION);
		}
	}

	private int buySlotID = -1;
	private boolean priceParsed = false;
	private boolean wonAuction = true;
	private boolean changeProfile = false;

	private void getPriceFromTooltip(List<Component> tooltip) {
		if (priceParsed) return;
		String minBid = null;
		String priceString = null;
		AtomicReference<String> stringAtomicReference = new AtomicReference<>("");

		for (Component text : tooltip) {
			String string = ChatFormatting.stripFormatting(text.getString());
			String thingToLookFor = (isBinAuction) ? "price:" : "new bid:";
			String lowerCase = string.toLowerCase(Locale.ENGLISH);
			if (lowerCase.contains(thingToLookFor)) {
				String[] split = string.split(":");
				if (split.length < 2) continue;
				priceString = split[1].trim();
			} else if (lowerCase.contains("minimum bid:") && !isBinAuction) {
				String[] split = string.split(":");
				if (split.length < 2) continue;
				minBid = split[1].replace("coins", "").replace(",", "").trim();
			} else if (lowerCase.contains("you pay:")) {
				String[] split = string.split(":");
				if (split.length < 2) continue;
				if (buyState != BuyState.CANT_AFFORD && !isBinAuction) {
					infoTextWidget.setMessage(Component.translatable("skyblocker.fancyAuctionHouse.youPay", split[1].trim()));
				}

			} else if (lowerCase.contains("top bid:")) { // Shows up when an auction ended and you lost
				wonAuction = false;
			} else if (lowerCase.contains("correct profile")) { // When an auction ended but on a different profile
				changeProfile = true;
				priceWidget.setMessage(Component.empty());
			} else if (lowerCase.contains("own auction")) { // it's yours
				changeState(BuyState.OWN_AUCTION);
			}
			text.visitUnbounded((style, asString) -> {
				// The regex removes [, ] and +. To ignore mvp++ rank and orange + in mvp+
				String res = Objects.equals(style.getColor(), TextColor.fromLegacyFormat(ChatFormatting.GOLD)) && !asString.matches(".*[]\\[+].*") && !asString.contains("Collect") ? asString : null;
				return Optional.ofNullable(res);
			}, Style.EMPTY).ifPresent(s -> stringAtomicReference.set(stringAtomicReference.get() + s));
		}

		if (priceString == null) priceString = stringAtomicReference.get();
		if (minBid != null) this.minBid = minBid;
		else this.minBid = priceString;
		priceText = Component.literal(priceString).setStyle(Style.EMPTY.applyFormat(ChatFormatting.BOLD).withColor(ChatFormatting.GOLD));
		priceWidget.setMessage(priceText);
		priceParsed = true;
		updateLayout();
	}

	public PopupScreen getConfirmPurchasePopup(Component title) {
		// This really shouldn't be possible to be null in its ACTUAL use case.
		//noinspection DataFlowIssue
		return new PopupScreen.Builder(this, title)
				.addButton(Component.translatable("text.skyblocker.confirm"), _ -> this.minecraft.gameMode.handleContainerInput(this.minecraft.player.containerMenu.containerId, 11, ContainerUtils.getContainerClickButton(InputConstants.MOUSE_BUTTON_LEFT), ContainerInput.PICKUP, minecraft.player))
				.addButton(Component.translatable("gui.cancel"), PopupScreen::onClose)
				.addMessage((isBinAuction ? Component.translatable("skyblocker.fancyAuctionHouse.price") : Component.translatable("skyblocker.fancyAuctionHouse.newBid")).append(" ").append(priceText))
				.onClose(() -> {
					// This really shouldn't be possible to be null in its ACTUAL use case.
					//noinspection DataFlowIssue
					this.minecraft.gameMode.handleContainerInput(this.minecraft.player.containerMenu.containerId, 15, ContainerUtils.getContainerClickButton(InputConstants.MOUSE_BUTTON_LEFT), ContainerInput.PICKUP, minecraft.player);
				})
				.build();
	}

	private enum BuyState {
		CANT_AFFORD,
		AFFORD,
		TOP_BID,
		COLLECT_AUCTION,
		CANCELLABLE_AUCTION,
		OWN_AUCTION,
		GRACE_PERIOD
	}
}
