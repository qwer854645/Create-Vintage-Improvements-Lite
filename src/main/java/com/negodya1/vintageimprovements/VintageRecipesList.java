package com.negodya1.vintageimprovements;

import com.negodya1.vintageimprovements.content.kinetics.grinder.PolishingRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VintageRecipesList {
    static List<CraftingRecipe> unpacking;
    static List<RecipeHolder<PolishingRecipe>> polishing;

    static public void init(MinecraftServer level) {
        unpacking = new ArrayList<>();

        polishing = level.getRecipeManager().getAllRecipesFor(VintageRecipes.POLISHING.getType());

        initUnpacking(level);
    }

    static void initUnpacking(MinecraftServer level) {
        List<CraftingRecipe> recipes = level.getRecipeManager()
                .getAllRecipesFor(RecipeType.CRAFTING)
                .stream()
                .map(RecipeHolder::value)
                .collect(Collectors.toList());
        for (CraftingRecipe recipe : recipes) {
            if (recipe.getIngredients().size() > 1) continue;

            unpacking.add(recipe);
        }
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
