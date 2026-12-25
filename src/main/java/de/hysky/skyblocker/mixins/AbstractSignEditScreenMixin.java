package de.hysky.skyblocker.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.bazaar.BazaarMax;
import de.hysky.skyblocker.skyblock.bazaar.BazaarQuickQuantities;
import de.hysky.skyblocker.skyblock.calculators.SignCalculator;
import de.hysky.skyblocker.skyblock.speedpreset.SpeedPresets;
import de.hysky.skyblocker.utils.Utils;

@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin extends Screen {
	@Shadow
	@Final
	private String[] messages;
	@Shadow
	private AbstractSignEditScreen.SignLineEditBox[] signLines;

	@Shadow
	public abstract void onClose();

	protected AbstractSignEditScreenMixin(Component title) {
		super(title);
	}

	@Inject(method = "init", at = @At("TAIL"))
	private void skyblocker$init(CallbackInfo ci) {
		if (Utils.isOnSkyblock()) {
			var config = SkyblockerConfigManager.get();
			if (isInputSign() && messages[3].equals("to order") && config.uiAndVisuals.bazaarQuickQuantities.enabled) {
				@Nullable Button[] buttons = BazaarQuickQuantities.getButtons(this.width, messages);
				for (Button button : buttons) if (button != null) addRenderableWidget(button);
			}
		}
	}

	@ModifyVariable(method = "setMessage", at = @At("HEAD"))
	private String skyblocker$lineEdited(String message, @Local(name = "line") int line) {
		boolean typedNewChar = message.length() > this.messages[line].length();
		char newestCharTyped = message.length() > 0 ? message.charAt(message.length() - 1) : '\0';

		if (typedNewChar && newestCharTyped == ' ' && Utils.isOnSkyblock()
				&& SkyblockerConfigManager.get().helpers.bazaar.enableBazaarMax
				&& this.isInputSign() && this.messages[3].equals("to order")) {
			String newMessage = BazaarMax.INSTANCE.expandMax(message);

			// Change the text box text to the new one
			this.signLines[line].setValue(newMessage);

			return newMessage;
		}

		return message;
	}

	@Inject(method = "extractBackground", at = @At("TAIL"))
	private void skyblocker$extractRenderStateSign(CallbackInfo ci, @Local(name = "graphics") GuiGraphicsExtractor graphics) {
		if (Utils.isOnSkyblock()) {
			var config = SkyblockerConfigManager.get();
			if (isSpeedInputSign() && config.general.speedPresets.enableSpeedPresets) {
				var presets = SpeedPresets.getInstance();
				if (presets.hasPreset(messages[0])) {
					graphics.centeredText(this.font, Component.literal(String.format("%s » %d", messages[0], presets.getPreset(messages[0]))).withStyle(ChatFormatting.GREEN),
							graphics.guiWidth() / 2, 55, 0xFFFFFFFF);
				}
			}
			//if the sign is being used to enter number send it to the sign calculator
			else if (isInputSign() && config.uiAndVisuals.inputCalculator.enabled) {
				SignCalculator.extractCalculator(graphics, messages[0], graphics.guiWidth() / 2, 55);
			}
		}
	}

	@Inject(method = "keyPressed", at = @At("HEAD"))
	private void skyblocker$keyPressed(KeyEvent input, CallbackInfoReturnable<Boolean> cir) {
		if (SkyblockerConfigManager.get().uiAndVisuals.inputCalculator.closeSignsWithEnter
				&& Utils.isOnSkyblock() && isInputSign()
				&& (input.isConfirmation())) this.onClose();
	}

	@Inject(method = "onDone", at = @At("HEAD"))
	private void skyblocker$finishEditing(CallbackInfo ci) {
		var config = SkyblockerConfigManager.get();
		if (Utils.isOnSkyblock()) {
			//if the sign is being used to enter the speed cap, retrieve the value from speed presets.
			if (isSpeedInputSign() && config.general.speedPresets.enableSpeedPresets) {
				var presets = SpeedPresets.getInstance();
				if (presets.hasPreset(messages[0])) {
					messages[0] = String.valueOf(presets.getPreset(messages[0]));
				}
			}
			//if the sign is being used to enter number get number from calculator for if maths has been done
			else if (isInputSign() && config.uiAndVisuals.inputCalculator.enabled) {
				boolean isPrice = messages[2].contains("price");
				String value = SignCalculator.getNewValue(isPrice);
				if (value.length() >= 15) {
					value = value.substring(0, 15);
				}
				messages[0] = value;
			}
		}
	}

	@Unique
	private static final String SPEED_INPUT_MARKER = "speed cap!";
	@Unique
	private static final String INPUT_SIGN_MARKER = "^^^^^^^^^^^^^^^";
	/** This is used for some things like the super craft amount input */
	@Unique
	private static final String ALT_INPUT_SIGN_MARKER = "^^^^^^";
	@Unique
	private static final String BAZAAR_FLIP_MARKER = "^^Flipping^^";
	@Unique
	private static final String SET_NAME_MARKER = "Enter name";

	@Unique
	private boolean isSpeedInputSign() {
		return messages[3].equals(SPEED_INPUT_MARKER);
	}

	/**
	 * Used to exclude search signs with {@link AbstractSignEditScreenMixin#INPUT_SIGN_MARKER}.
	 * <br> Works for /recipes & /shards signs
	 */
	@Unique
	private boolean isInputSearchSign() {
		return messages[2].endsWith("your") || messages[2].endsWith("query");
	}

	@Unique
	private boolean isSetNameSign() {
		return messages[2].equals(SET_NAME_MARKER);
	}

	/**
	 * Used to exclude search signs with {@link AbstractSignEditScreenMixin#ALT_INPUT_SIGN_MARKER}
	 * <br> Works for the /bestiary sign
	 */
	@Unique
	private boolean isAltInputSearchSign() {
		return messages[2].endsWith("your");
	}

	@Unique
	private boolean isInputSign() {
		return messages[1].equals(INPUT_SIGN_MARKER) && !isInputSearchSign() || messages[1].equals(ALT_INPUT_SIGN_MARKER) && !isAltInputSearchSign() && !isSetNameSign() || messages[1].equals(BAZAAR_FLIP_MARKER);
	}
}
