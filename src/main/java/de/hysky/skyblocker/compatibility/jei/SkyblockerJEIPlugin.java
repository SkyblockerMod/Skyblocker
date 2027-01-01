package de.hysky.skyblocker.compatibility.jei;

import java.util.List;
import java.util.function.Predicate;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.handlers.IGlobalGuiHandler;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.fabric.events.JeiLifecycleEvents;
import mezz.jei.library.ingredients.subtypes.SubtypeInterpreters;
import mezz.jei.library.load.registration.SubtypeRegistration;

import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.mixins.accessors.AbstractContainerScreenAccessor;
import de.hysky.skyblocker.skyblock.garden.GardenPlots;
import de.hysky.skyblocker.skyblock.garden.visitor.VisitorHelper;
import de.hysky.skyblocker.skyblock.itemlist.ItemRepository;
import de.hysky.skyblocker.skyblock.itemlist.recipes.SkyblockCraftingRecipe;
import de.hysky.skyblocker.skyblock.itemlist.recipes.SkyblockForgeRecipe;
import de.hysky.skyblocker.skyblock.itemlist.recipes.SkyblockKatUpgradeRecipe;
import de.hysky.skyblocker.skyblock.itemlist.recipes.SkyblockNpcShopRecipe;
import de.hysky.skyblocker.skyblock.museum.MuseumManager;
import de.hysky.skyblocker.skyblock.storageoverlay.StorageOverlayScreen;
import de.hysky.skyblocker.utils.FlexibleItemStack;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.datafixer.ItemStackComponentizationFixer;

@JeiPlugin
public class SkyblockerJEIPlugin implements IModPlugin {
	private SkyblockCraftingRecipeCategory skyblockCraftingRecipeCategory;
	private SkyblockForgeRecipeCategory skyblockForgeRecipeCategory;
	private SkyblockNpcShopRecipeCategory skyblockNpcShopRecipeCategory;
	private SkyblockKatUpgradeRecipeCategory skyblockKatUpgradeRecipe;

	public static void trickJEIIntoLoadingRecipes() {
		JeiLifecycleEvents.AFTER_RECIPES_UPDATED.invoker().run();
	}

	@Override
	public Identifier getPluginUid() {
		return SkyblockerMod.id("skyblock");
	}

	@Override
	public void registerItemSubtypes(ISubtypeRegistration registration) {
		@SuppressWarnings("unused")
		SubtypeInterpreters interpreters = ((SubtypeRegistration) registration).getInterpreters();
		ItemRepository.getItemsStream().filter(stack -> !interpreters.contains(VanillaTypes.ITEM_STACK, stack.getStackOrThrow())).map(FlexibleItemStack::getStackOrThrow).distinct().forEach(item ->
				registration.registerSubtypeInterpreter(item.getItem(), (stack, _) -> ItemStackComponentizationFixer.componentsAsString(stack))
		);
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		this.skyblockCraftingRecipeCategory = new SkyblockCraftingRecipeCategory(registration.getJeiHelpers().getGuiHelper());
		registration.addRecipeCategories(this.skyblockCraftingRecipeCategory);

		this.skyblockForgeRecipeCategory = new SkyblockForgeRecipeCategory(registration.getJeiHelpers().getGuiHelper());
		registration.addRecipeCategories(this.skyblockForgeRecipeCategory);

		this.skyblockNpcShopRecipeCategory = new SkyblockNpcShopRecipeCategory(registration.getJeiHelpers().getGuiHelper());
		registration.addRecipeCategories(this.skyblockNpcShopRecipeCategory);

		this.skyblockKatUpgradeRecipe = new SkyblockKatUpgradeRecipeCategory(registration.getJeiHelpers().getGuiHelper());
		registration.addRecipeCategories(this.skyblockKatUpgradeRecipe);
	}

	@Override
	public void registerGuiHandlers(IGuiHandlerRegistration registration) {
		registration.addGuiContainerHandler(ContainerScreen.class, new GenericContainerHandler());
		registration.addGuiContainerHandler(InventoryScreen.class, new InventoryContainerHandler());
		registration.addGuiContainerHandler(StorageOverlayScreen.class, new StorageOverlayHandler());
		registration.addGlobalGuiHandler(new GlobalHandler());
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		registration.getIngredientManager().addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, ItemRepository.getItems().stream().filter(Predicate.not(FlexibleItemStack::isEmpty)).map(FlexibleItemStack::getStackOrThrow).toList());
		registration.addRecipes(this.skyblockCraftingRecipeCategory.getRecipeType(), ItemRepository.getRecipesStream().filter(SkyblockCraftingRecipe.class::isInstance).map(SkyblockCraftingRecipe.class::cast).toList());
		registration.addRecipes(this.skyblockForgeRecipeCategory.getRecipeType(), ItemRepository.getRecipesStream().filter(SkyblockForgeRecipe.class::isInstance).map(SkyblockForgeRecipe.class::cast).toList());
		registration.addRecipes(this.skyblockNpcShopRecipeCategory.getRecipeType(), ItemRepository.getRecipesStream().filter(SkyblockNpcShopRecipe.class::isInstance).map(SkyblockNpcShopRecipe.class::cast).toList());
		registration.addRecipes(this.skyblockKatUpgradeRecipe.getRecipeType(), ItemRepository.getRecipesStream().filter(SkyblockKatUpgradeRecipe.class::isInstance).map(SkyblockKatUpgradeRecipe.class::cast).toList());
	}

	private static class GenericContainerHandler implements IGuiContainerHandler<ContainerScreen> {
		@Override
		public List<Rect2i> getGuiExtraAreas(ContainerScreen containerScreen) {
			if (!Utils.isOnSkyblock() || !SkyblockerConfigManager.get().uiAndVisuals.museumOverlay || !containerScreen.getTitle().getString().contains("Museum")) return List.of();
			AbstractContainerScreenAccessor accessor = (AbstractContainerScreenAccessor) containerScreen;
			return List.of(new Rect2i(accessor.getX() + accessor.getImageWidth() + 4, accessor.getY(), MuseumManager.BACKGROUND_WIDTH, MuseumManager.BACKGROUND_HEIGHT));
		}
	}

	private static class InventoryContainerHandler implements IGuiContainerHandler<InventoryScreen> {
		@Override
		public List<Rect2i> getGuiExtraAreas(InventoryScreen containerScreen) {
			if (!SkyblockerConfigManager.get().farming.plotsWidget.enabled || !Utils.isInGarden() || GardenPlots.widget == null) return List.of();
			return List.of(new Rect2i(GardenPlots.widget.getX(), GardenPlots.widget.getY(), GardenPlots.widget.getWidth(), GardenPlots.widget.getHeight()));
		}
	}

	private static class StorageOverlayHandler implements IGuiContainerHandler<StorageOverlayScreen> {
		@Override
		public List<Rect2i> getGuiExtraAreas(StorageOverlayScreen screen) {
			if (SkyblockerConfigManager.get().uiAndVisuals.storageOverlay.hideItemList)
				return List.of(new Rect2i(0, 0, screen.width, screen.height));
			return List.of(screen.getMainExclusionZone(), screen.getButtonsExclusionZone());
		}
	}

	private static class GlobalHandler implements IGlobalGuiHandler {
		@Override
		public List<Rect2i> getGuiExtraAreas() {
			if (!Utils.isOnSkyblock() || !VisitorHelper.shouldRender()) return List.of();
			return VisitorHelper.getExclusionZones();
		}
	}
}
