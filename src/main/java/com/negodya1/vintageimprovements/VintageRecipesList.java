package com.negodya1.vintageimprovements;

import com.negodya1.vintageimprovements.content.kinetics.grinder.PolishingRecipe;
import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.crafter.MechanicalCraftingRecipe;
import com.simibubi.create.foundation.item.ItemHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class VintageRecipesList {
	static List<CraftingRecipe> unpacking = List.of();
	static Map<Item, CraftingRecipe> unpackingByInput = Map.of();
	static List<RecipeHolder<PolishingRecipe>> polishing;

	static public void init(MinecraftServer level) {
		unpacking = new ArrayList<>();
		polishing = level.getRecipeManager().getAllRecipesFor(VintageRecipes.POLISHING.getType());
		initUnpacking(level);
	}

	static void initUnpacking(MinecraftServer level) {
		List<RecipeHolder<CraftingRecipe>> recipes = level.getRecipeManager()
				.getAllRecipesFor(RecipeType.CRAFTING);
		List<RecipeHolder<CraftingRecipe>> unpackingRecipes =
				findUnpackingRecipes(recipes, level.registryAccess());
		unpacking = unpackingRecipes
				.stream()
				.map(RecipeHolder::value)
				.collect(Collectors.toList());

		Map<Item, CraftingRecipe> recipesByInput = new HashMap<>();
		List<RecipeHolder<CraftingRecipe>> packingRecipes = findPackingRecipes(recipes);
		for (RecipeHolder<CraftingRecipe> unpackingHolder : unpackingRecipes) {
			for (RecipeHolder<CraftingRecipe> packingHolder : packingRecipes) {
				if (!isReversePair(unpackingHolder.value(), packingHolder.value(), level.registryAccess())) continue;
				ItemStack packedResult = packingHolder.value().getResultItem(level.registryAccess());
				recipesByInput.putIfAbsent(packedResult.getItem(), unpackingHolder.value());
			}
		}
		unpackingByInput = Map.copyOf(recipesByInput);
	}

	/**
	 * Mirrors Create's automatic packing rule, then keeps only the reverse
	 * recipes that turn the packed result back into the same 4 or 9 items.
	 */
	public static List<RecipeHolder<CraftingRecipe>> findUnpackingRecipes(
			List<? extends RecipeHolder<?>> recipes, HolderLookup.Provider registries) {
		List<RecipeHolder<CraftingRecipe>> result = new ArrayList<>();
		List<RecipeHolder<CraftingRecipe>> packingRecipes = findPackingRecipes(recipes);

		for (RecipeHolder<?> holder : recipes) {
			if (!(holder.value() instanceof CraftingRecipe unpackingRecipe)) continue;
			if (!isUnpackingRecipe(holder, unpackingRecipe, packingRecipes, registries)) continue;

			@SuppressWarnings("unchecked")
			RecipeHolder<CraftingRecipe> craftingHolder =
					(RecipeHolder<CraftingRecipe>) (RecipeHolder<?>) holder;
			result.add(craftingHolder);
		}

		return result;
	}

	private static List<RecipeHolder<CraftingRecipe>> findPackingRecipes(
			List<? extends RecipeHolder<?>> recipes) {
		List<RecipeHolder<CraftingRecipe>> packingRecipes = new ArrayList<>();

		for (RecipeHolder<?> holder : recipes) {
			if (!(holder.value() instanceof CraftingRecipe packingRecipe)) continue;
			if (packingRecipe instanceof MechanicalCraftingRecipe) continue;
			if (AllRecipeTypes.shouldIgnoreInAutomation(holder)) continue;

			NonNullList<Ingredient> ingredients = packingRecipe.getIngredients();
			if ((ingredients.size() != 4 && ingredients.size() != 9)
					|| !ItemHelper.matchAllIngredients(ingredients)) continue;

			@SuppressWarnings("unchecked")
			RecipeHolder<CraftingRecipe> craftingHolder =
					(RecipeHolder<CraftingRecipe>) (RecipeHolder<?>) holder;
			packingRecipes.add(craftingHolder);
		}

		return packingRecipes;
	}

	private static boolean isUnpackingRecipe(RecipeHolder<?> unpackingHolder, CraftingRecipe unpackingRecipe,
											 List<RecipeHolder<CraftingRecipe>> packingRecipes,
											 HolderLookup.Provider registries) {
		if (AllRecipeTypes.shouldIgnoreInAutomation(unpackingHolder)) return false;

		for (RecipeHolder<CraftingRecipe> holder : packingRecipes) {
			if (isReversePair(unpackingRecipe, holder.value(), registries)) return true;
		}

		return false;
	}

	private static boolean isReversePair(CraftingRecipe unpackingRecipe, CraftingRecipe packingRecipe,
										 HolderLookup.Provider registries) {
		NonNullList<Ingredient> unpackingIngredients = unpackingRecipe.getIngredients();
		if (unpackingIngredients.size() != 1 || unpackingIngredients.get(0).isEmpty()) return false;

		ItemStack unpackedResult = unpackingRecipe.getResultItem(registries);
		int unpackedCount = unpackedResult.getCount();
		if (unpackedResult.isEmpty() || (unpackedCount != 4 && unpackedCount != 9)) return false;

		NonNullList<Ingredient> packingIngredients = packingRecipe.getIngredients();
		if (packingIngredients.size() != unpackedCount) return false;

		ItemStack packedResult = packingRecipe.getResultItem(registries);
		if (packedResult.isEmpty() || packedResult.getCount() != 1
				|| !unpackingIngredients.get(0).test(packedResult)) return false;

		for (Ingredient ingredient : packingIngredients) {
			if (!ingredient.test(unpackedResult)) return false;
		}

		return true;
	}

	public static Optional<CraftingRecipe> findUnpacking(ItemStack stack) {
		if (stack.isEmpty()) return Optional.empty();

		CraftingRecipe recipe = unpackingByInput.get(stack.getItem());
		if (recipe == null || !recipe.getIngredients().get(0).test(stack)) return Optional.empty();
		return Optional.of(recipe);
	}

	static public List<CraftingRecipe> getUnpacking() {
		return unpacking;
	}

	static public boolean isPolishing(Recipe<?> r) {
		if (polishing == null) return true;
		if (polishing.isEmpty()) return true;

		for (RecipeHolder<PolishingRecipe> holder : polishing)
			for (ItemStack stack : r.getIngredients().get(0).getItems())
				if (holder.value().getIngredients().get(0).test(stack)) return false;

		return true;
	}
}
