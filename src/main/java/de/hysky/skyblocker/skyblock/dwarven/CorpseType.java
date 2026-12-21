package de.hysky.skyblocker.skyblock.dwarven;

import java.util.Locale;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.serialization.Codec;

import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.arguments.StringRepresentableArgument;
import net.minecraft.util.StringRepresentable;

import de.hysky.skyblocker.utils.ItemUtils;

public enum CorpseType implements StringRepresentable {
	LAPIS("LAPIS_ARMOR_HELMET", null, ChatFormatting.BLUE), // dark blue looks bad and these two never exist in same shaft
	UMBER("ARMOR_OF_YOG_HELMET", "UMBER_KEY", ChatFormatting.GOLD),
	TUNGSTEN("MINERAL_HELMET", "TUNGSTEN_KEY", ChatFormatting.GRAY),
	VANGUARD("VANGUARD_HELMET", "SKELETON_KEY", ChatFormatting.AQUA),
	UNKNOWN("UNKNOWN", null, ChatFormatting.RED);

	public static final Codec<CorpseType> CODEC = StringRepresentable.fromEnum(CorpseType::values);
	public final String helmetItemId;
	public final String keyItemId;
	public final ChatFormatting color;

	CorpseType(String helmetItemId, String keyItemId, ChatFormatting color) {
		this.helmetItemId = helmetItemId;
		this.keyItemId = keyItemId;
		this.color = color;
	}

	static CorpseType fromHelmetItemId(String helmetItemId) {
		for (CorpseType value : values()) {
			if (value.helmetItemId.equals(helmetItemId)) {
				return value;
			}
		}
		return UNKNOWN;
	}

	@Override
	public String getSerializedName() {
		return name().toLowerCase(Locale.ENGLISH);
	}

	/**
	 * @return the price of the key item for this corpse type
	 * @throws IllegalStateException when there's no price found for the key item, or when the corpse type is UNKNOWN
	 */
	public double getKeyPrice() throws IllegalStateException {
		return switch (this) {
			case UNKNOWN -> throw new IllegalStateException("There's no key or key price for the UNKNOWN corpse type!");
			case LAPIS -> 0; // Lapis corpses don't need a key
			default -> ItemUtils.getItemPrice(keyItemId).orElseThrow(() -> new IllegalStateException("No price found for key item `" + keyItemId + "`!"));
		};
	}

	public static class CorpseTypeArgumentType extends StringRepresentableArgument<CorpseType> {
		private static final CorpseTypeArgumentType INSTANCE = new CorpseTypeArgumentType();
		private static final SerializableArgument.Type<CorpseTypeArgumentType> TYPE = SerializableArgument.singletonType(INSTANCE);

		private CorpseTypeArgumentType() {
			super(CODEC, CorpseType::values);
		}

		static ArgumentType<CorpseType> corpseType() {
			return INSTANCE.toBrigadier();
		}

		static <S> CorpseType getCorpseType(CommandContext<S> context, String name) {
			return context.getArgument(name, CorpseType.class);
		}

		@Override
		public Type<? extends StringRepresentableArgument<CorpseType>> type() {
			return TYPE;
		}
	}
}
