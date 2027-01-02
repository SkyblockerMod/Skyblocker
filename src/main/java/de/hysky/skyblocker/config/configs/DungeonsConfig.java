package de.hysky.skyblocker.config.configs;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.language.I18n;

import de.hysky.skyblocker.skyblock.dungeon.DungeonClass;
import de.hysky.skyblocker.skyblock.dungeon.DungeonMapLabels;
import de.hysky.skyblocker.utils.waypoint.Waypoint;

public class DungeonsConfig {
	public boolean fancyPartyFinder = false;

	public boolean markTakenClass = true;

	public PartyRequirements partyRequirements = new PartyRequirements();

	public PartyLeader partyLeader = new PartyLeader();

	public boolean croesusHelper = true;

	public boolean salvageHelper = true;

	public boolean onlyHighlightDonatedItems = false;

	public boolean sellableItemsHighlighter = true;

	public boolean bloodCampHelper = false;

	public boolean playerSecretsTracker = false;

	public boolean classBasedPlayerGlow = true;

	public boolean starredMobGlow = true;

	public boolean starredMobBoundingBoxes = false;

	public boolean highlightDoorKeys = true;

	public boolean allowDroppingProtectedItems = false;

	@Deprecated
	public transient boolean dungeonSplits = false;

	public boolean hideSoulweaverSkulls = false;

	public DungeonMap dungeonMap = new DungeonMap();

	public SpiritLeapOverlay leapOverlay = new SpiritLeapOverlay();

	public PuzzleSolvers puzzleSolvers = new PuzzleSolvers();

	public TheProfessor theProfessor = new TheProfessor();

	public Livid livid = new Livid();

	public Terminals terminals = new Terminals();

	public Devices devices = new Devices();

	public Goldor goldor = new Goldor();

	public TerminalHud terminalHud = new TerminalHud();

	public SecretWaypoints secretWaypoints = new SecretWaypoints();

	public SecretSync secretSync = new SecretSync();

	public RareRoomAlert rareRoomAlert = new RareRoomAlert();

	public MimicMessage mimicMessage = new MimicMessage();

	public PrinceMessage princeMessage = new PrinceMessage();

	public BatMessage batMessage = new BatMessage();

	public DoorHighlight doorHighlight = new DoorHighlight();

	public DungeonScore dungeonScore = new DungeonScore();

	public DungeonChestProfit dungeonChestProfit = new DungeonChestProfit();

	public static class PartyRequirements {
		public MinimumCompletion minimumCompletion = MinimumCompletion.NONE;

		/**
		 * In seconds, 900 means there is no limit.
		 */
		public int maximumTime = 900;

		/**
		 * 0 means there is no minimum.
		 */
		public int minimumMagicalPower = 0;

		/**
		 * @return whether there is nothing to check. The maximum time needs a minimum completion.
		 */
		public boolean isEmpty() {
			return minimumCompletion == MinimumCompletion.NONE && minimumMagicalPower == 0;
		}
	}

	public enum MinimumCompletion {
		NONE,
		COMPLETED,
		S,
		S_PLUS;

		@Override
		public String toString() {
			return I18n.get("skyblocker.config.dungeons.partyRequirements.minimumCompletion." + name());
		}
	}

	public static class PartyLeader {
		public boolean kickUnmetRequirements = false;

		public boolean kickDuplicateClasses = false;

		public DuplicateToKeep duplicateToKeep = DuplicateToKeep.FIRST;

		public boolean onlyMyClass = false;

		public List<DungeonClass> allowedDuplicates = new ArrayList<>();

		/**
		 * Any duplicate is allowed if nothing but these classes is missing.
		 */
		public List<DungeonClass> allowDuplicatesWhenMissing = new ArrayList<>();

		public boolean announceKicks = false;

		public boolean delistAlert = false;

		public boolean enterWhenFull = false;
	}

	public enum DuplicateToKeep {
		FIRST,
		HIGHER_CLASS_LEVEL,
		HIGHER_MAGICAL_POWER;

		@Override
		public String toString() {
			return I18n.get("skyblocker.config.dungeons.partyLeader.duplicateToKeep." + name());
		}
	}

	public static class DungeonMap {
		public boolean enableMap = true;

		public boolean showScoreMap = false;

		public boolean fancyMap = true;

		public boolean showSelfHead = true;

		public boolean showRoomLabels = true;

		public DungeonMapLabels.RoomLabelType roomLabelType = DungeonMapLabels.RoomLabelType.ROOM_NAME_AND_SECRETS_FOUND;

		public boolean hideCheckmarks = true;

		public boolean showOutline = true;

		public boolean backgroundBlur = false;

		public float mapScaling = 1f;

		public int mapX = 2;

		public int mapY = 2;
	}

	public static class SpiritLeapOverlay {
		public boolean enableLeapOverlay = true;

		public boolean leapKeybinds = true;

		public boolean showMap = true;

		public float scale = 1.2f;

		public boolean enableLeapMessage = false;

		public String leapMessage = "Leaped to [name]!";
	}

	public static class PuzzleSolvers {
		public boolean solveTicTacToe = true;

		public boolean solveThreeWeirdos = true;

		public boolean creeperSolver = true;

		@Deprecated
		public transient boolean solveWaterboard = true;

		public boolean waterboardOneFlow = true;

		public boolean previewWaterPath = true;

		public boolean previewLeverEffects = true;

		public boolean blazeSolver = true;

		public boolean solveBoulder = true;

		public boolean solveIceFill = true;

		public boolean solveSilverfish = true;

		public boolean solveTrivia = true;

		public boolean solveTeleportMaze = true;
	}

	public static class TheProfessor {
		public boolean fireFreezeStaffTimer = true;

		public boolean floor3GuardianHealthDisplay = true;
	}

	public static class Livid {
		public boolean enableSolidColor = false;

		public Color customColor = Color.RED;

		public boolean enableLividColorGlow = false;

		public boolean enableLividColorBoundingBox = true;

		public boolean enableLividColorText = false;

		public boolean enableLividColorTitle = false;

		public String lividColorText = "The livid color is [color]";
	}

	public static class Terminals {
		public boolean solveColor = true;

		public boolean solveSameColor = true;

		public boolean solveOrder = true;

		public boolean solveStartsWith = true;

		public boolean blockIncorrectClicks = false;
	}

	public static class Devices {
		public boolean solveSimonSays = true;

		public boolean solveLightsOn = true;

		public boolean solveArrowAlign = true;

		public boolean solveTargetPractice = true;
	}

	public static class Goldor {
		public boolean enableGoldorWaypoints = true;

		public Waypoint.Type waypointType = Waypoint.Type.WAYPOINT;
	}

	public static class TerminalHud {
		public boolean enableTerminalHud = false;

		public boolean showTerminalStatus = true;

		public boolean showPlayerAtTerminal = true;

		public boolean showTerminals = true;

		public boolean showDevice = true;

		public boolean showLevers = true;

		public boolean showGate = true;
	}


	public static class SecretWaypoints {
		@Deprecated
		public transient boolean enableRoomMatching = true;

		public boolean enableSecretWaypoints = true;

		public Waypoint.Type waypointType = Waypoint.Type.WAYPOINT;

		public boolean adaptiveBoxSize = false;

		public boolean showSecretText = true;

		public boolean enableEntranceWaypoints = true;

		public boolean enableSuperboomWaypoints = true;

		public boolean enableChestWaypoints = true;

		public boolean enableItemWaypoints = true;

		public boolean enableBatWaypoints = true;

		public boolean enableWitherWaypoints = true;

		public boolean enableRedstoneKeyWaypoints = true;

		public boolean enableLeverWaypoints = true;

		public boolean enableFairySoulWaypoints = true;

		public boolean enableStonkWaypoints = true;

		public boolean enableAotvWaypoints = true;

		public boolean enablePearlWaypoints = true;

		public boolean enablePrinceWaypoints = true;

		public boolean enableDefaultWaypoints = true;
	}

	public static class SecretSync {
		public boolean receiveRoomMatch = true;

		public boolean receiveRoomSecretCount = true;

		public boolean hideReceivedWaypoints = true;
	}

	public static class RareRoomAlert {
		public boolean enabled = false;

		public boolean showForTrinity = true;

		public boolean showForTomioka = false;

		public boolean showForDuncan = false;
	}

	public static class MimicMessage {
		public boolean sendMimicMessage = true;

		@Deprecated
		public transient String mimicMessage = "Mimic dead!";
	}

	public static class PrinceMessage {
		public boolean sendPrinceMessage = true;

		@Deprecated
		public transient String princeMessage = "Prince dead!";
	}

	public static class BatMessage {
		public boolean sendBatMessage = true;
	}

	public static class DoorHighlight {
		public boolean enableDoorHighlight = true;

		public Type doorHighlightType = Type.OUTLINED_HIGHLIGHT;

		public enum Type {
			HIGHLIGHT,
			OUTLINED_HIGHLIGHT,
			OUTLINE;

			@Override
			public String toString() {
				return I18n.get("skyblocker.config.dungeons.doorHighlight.doorHighlightType.type." + name());
			}
		}
	}

	public static class DungeonScore {
		public boolean enableDungeonScore270Message = false;

		public boolean enableDungeonScore270Title = false;

		public boolean enableDungeonScore270Sound = false;

		public String dungeonScore270Message = "270 Score Reached!";

		public boolean enableDungeonScore300Message = true;

		public boolean enableDungeonScore300Title = true;

		public boolean enableDungeonScore300Sound = true;

		public String dungeonScore300Message = "300 Score Reached!";

		public boolean enableDungeonCryptsMessage = true;

		public int dungeonCryptsMessageThreshold = 250;

		public String dungeonCryptsMessage = "Crypts: [crypts]/5";

		public boolean enableScoreHUD = true;

		public int scoreX = 29;

		public int scoreY = 134;

		public float scoreScaling = 1f;
	}

	public static class DungeonChestProfit {
		public boolean enableProfitCalculator = true;

		public boolean includeKismet = false;

		public boolean includeEssence = true;

		public boolean croesusProfit = true;

		public int neutralThreshold = 1000;

		public ChatFormatting neutralColor = ChatFormatting.DARK_GRAY;

		public ChatFormatting profitColor = ChatFormatting.DARK_GREEN;

		public ChatFormatting lossColor = ChatFormatting.RED;

		public ChatFormatting incompleteColor = ChatFormatting.BLUE;
	}

}
