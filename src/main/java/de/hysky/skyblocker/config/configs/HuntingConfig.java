package de.hysky.skyblocker.config.configs;

import java.awt.Color;

import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.util.CommonColors;

import de.hysky.skyblocker.utils.SkyBlockColors;

public class HuntingConfig {
	public HuntingBox huntingBox = new HuntingBox();

	public MoongladeMobs moongladeMobs = new MoongladeMobs();

	public TorrhusMobs torrhusMobs = new TorrhusMobs();

	public Safari safari = new Safari();

	public CavernBiome cavernBiome = new CavernBiome();

	public ForestBiome forestBiome = new ForestBiome();

	public HauntedBiome hauntedBiome = new HauntedBiome();

	public IcyBiome icyBiome = new IcyBiome();

	public FloorDrops floorDrops = new FloorDrops();

	@Deprecated
	public transient LassoHud lassoHud = new LassoHud();

	public static class HuntingBox {
		public boolean enabled = true;
	}

	public static class MoongladeMobs {
		public boolean silencePhantoms = true;

		public boolean highlightHideonleaf = true;

		public Color hideonleafGlowColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.yellow(), false);

		public boolean highlightShellwise = true;

		public Color shellwiseGlowColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.orange(), false);

		public boolean highlightCoralot = true;

		public Color coralotGlowColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.blue(), false);

		public boolean highlightInvisibug = true;

		public Color invisibugGlowColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.cyan(), false);
	}

	public static class TorrhusMobs {
		public boolean highlightHideonsun = true;

		public Color hideonsunHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.cyan(), false);

		public boolean highlightBlueJay = true;

		public Color blueJayHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.green(), false);
	}

	public static class Safari {
		public boolean silencePhantoms = true;

		public boolean highlightSparklingCritters = false;

		public Color sparklingCritterHighlightColor = new Color(SkyBlockColors.GOLD.getValue(), false);

		public boolean critterCapsuleHelper = false;

		public Color critterCapsuleHelperColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.green(), false);
	}

	public static class CavernBiome {
		public boolean highlightRockmiteMounds = true;

		public Color rockmiteMoundHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.lightBlue(), false);
	}

	public static class ForestBiome {
		public boolean highlightHideonfloor = true;

		public Color hideonfloorHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.magenta(), false);
	}

	public static class HauntedBiome {
		public boolean highlightDuplico = true;

		public Color duplicoHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.red(), false);

		public boolean highlightBloodbat = true;

		public Color bloodbatHighlightColor = new Color(AbstractSignRenderer.BRIGHT_TEXT_COLORS.lime(), false);

		public boolean ignoreSlotLockingForShiningCoins = false;
	}

	public static class IcyBiome {
		public boolean hideColdOverlay = false;
	}

	public static class FloorDrops {
		public boolean highlightFloorDrops = true;

		public Color floorDropHighlightColor = new Color(CommonColors.TEXTURE_TINT_COLORS.orange(), false);
	}

	public static class LassoHud {
		public boolean enabled = true;
	}
}
