package de.hysky.skyblocker;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import de.hysky.skyblocker.annotations.EnumDisabledValue;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.tabhud.screenbuilder.WidgetManager;
import de.hysky.skyblocker.utils.Constants;

/**
 * Command helper for disabling every configurable feature.
 */
public class DisableAll {
	protected static final Logger LOGGER = LogUtils.getLogger();

	@Init
	public static void init() {
		ClientCommandRegistrationCallback.EVENT.register(DisableAll::registerCommand);
	}

	private static final long CONFIRM_TIMEOUT = 30_000L; // 30 seconds
	private static long confirmAllowedUntil;

	private static void registerCommand(CommandDispatcher<FabricClientCommandSource> dispatcher, net.minecraft.commands.CommandBuildContext registryAccess) {
		dispatcher.register(ClientCommands.literal(SkyblockerMod.NAMESPACE)
				.then(ClientCommands.literal("disableAll")
						.executes(DisableAll::confirmMessage)
						.then(ClientCommands.literal("confirm")
								.executes(DisableAll::disableAll)))
		);
	}

	private static int confirmMessage(CommandContext<FabricClientCommandSource> context) {
		confirmAllowedUntil = System.currentTimeMillis() + CONFIRM_TIMEOUT;
		MutableComponent confirm = Component.translatable("skyblocker.disableAll.confirmYes").withStyle(ChatFormatting.RED)
				.withStyle(style -> style.withClickEvent(new ClickEvent.RunCommand("/" + SkyblockerMod.NAMESPACE + " disableAll confirm")));
		context.getSource().sendFeedback(Constants.PREFIX.get().append(Component.translatable("skyblocker.disableAll.confirm", confirm)));
		return Command.SINGLE_SUCCESS;
	}

	@SuppressWarnings("SameReturnValue")
	private static int disableAll(CommandContext<FabricClientCommandSource> context) {
		if (System.currentTimeMillis() > confirmAllowedUntil) {
			context.getSource().sendError(Constants.PREFIX.get().append(Component.translatable("skyblocker.disableAll.notPending").withStyle(ChatFormatting.RED)));
			return Command.SINGLE_SUCCESS;
		}
		confirmAllowedUntil = 0;
		try {
			disableAll();
			context.getSource().sendFeedback(Constants.PREFIX.get().append(Component.translatable("skyblocker.disableAll.success").withStyle(ChatFormatting.RED)));
		} catch (Exception e) {
			LOGGER.error("[Skyblocker DisableAll] Failed to disable all features", e);
			context.getSource().sendError(Constants.PREFIX.get().append(Component.translatable("skyblocker.disableAll.failed").withStyle(ChatFormatting.RED)));
		}
		return Command.SINGLE_SUCCESS;
	}

	protected static void disableAll() {
		SkyblockerConfigManager.update(config -> {
			try {
				disableEntries(config);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		});
		WidgetManager.removeAll();
		WidgetManager.saveConfig();
	}

	/**
	 * Recursively sets all boolean fields within our configuration classes to
	 * {@code false}. Previously this relied on the {@code SerialEntry} annotation
	 * from YACL, but the configuration system no longer uses it.
	 */
	protected static void disableEntries(Object target) throws IllegalAccessException {
		for (Field field : target.getClass().getDeclaredFields()) {
			if (Modifier.isStatic(field.getModifiers())) continue;
			if (field.isAnnotationPresent(Ignored.class)) continue;

			field.setAccessible(true);
			Object value = field.get(target);
			Class<?> type = field.getType();
			if (type == boolean.class) {
				field.setBoolean(target, false);
			} else if (type == Boolean.class) {
				field.set(target, false);
			} else if (value instanceof Map<?, ?>) {
				@SuppressWarnings("unchecked")
				Map<Object, Object> m = (Map<Object, Object>) value;
				for (Map.Entry<Object, Object> entry : m.entrySet()) {
					if (entry.getValue() instanceof Boolean) {
						m.put(entry.getKey(), Boolean.FALSE);
					}
				}
			} else if (type.isEnum()) {
				Field[] declaredFields = type.getDeclaredFields();
				if (declaredFields.length == 0) continue;
				Optional<Field> option = Arrays.stream(declaredFields).filter(f -> f.getAnnotation(EnumDisabledValue.class) != null).findFirst();
				if (option.isEmpty()) continue;
				field.set(target, option.get().get(type));
			} else if (value != null && SkyblockerConfigManager.isConfigClass(type)) {
				disableEntries(value);
			}
		}
	}

	/// Annotating a field with this causes it to be ignored by Disable All.
	@Target(ElementType.FIELD)
	@Retention(RetentionPolicy.RUNTIME)
	public @interface Ignored {
	}
}
