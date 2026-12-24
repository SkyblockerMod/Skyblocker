package de.hysky.skyblocker.utils;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Items;

public class FlexibleItemStackTest {
	@BeforeAll
	public static void setupEnvironment() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
		// Item components are only bound once in a world, so bind the vanilla values these tests rely on
		Items.CARROT_ON_A_STICK.builtInRegistryHolder().bindComponents(DataComponentMap.builder().set(DataComponents.MAX_STACK_SIZE, 1).set(DataComponents.MAX_DAMAGE, 25).set(DataComponents.DAMAGE, 0).build());
		Items.DIAMOND_SWORD.builtInRegistryHolder().bindComponents(DataComponentMap.builder().set(DataComponents.MAX_STACK_SIZE, 1).build());
	}

	@AfterAll
	public static void unbindComponents() {
		Items.CARROT_ON_A_STICK.builtInRegistryHolder().bindComponents(null);
		Items.DIAMOND_SWORD.builtInRegistryHolder().bindComponents(null);
	}

	/// 26.4's {@code ItemStack.validateStrict} rejects broken items, but repo items use damage values for textures.
	@Test
	void brokenItemsCreateStacks() {
		DataComponentPatch patch = DataComponentPatch.builder().set(DataComponents.DAMAGE, 25).build();
		FlexibleItemStack stack = new FlexibleItemStack(BuiltInRegistries.ITEM.wrapAsHolder(Items.CARROT_ON_A_STICK), 1, patch);

		Assertions.assertEquals(25, stack.getStackOrThrow().getDamageValue());
	}

	@Test
	void oversizedStacksAreStillRejected() {
		FlexibleItemStack stack = new FlexibleItemStack(BuiltInRegistries.ITEM.wrapAsHolder(Items.DIAMOND_SWORD), 2, DataComponentPatch.EMPTY);

		Assertions.assertNull(stack.getStack());
	}
}
