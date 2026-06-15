package com.negodya1.vintageimprovements.compat.jei.category;

import com.negodya1.vintageimprovements.compat.jei.category.animations.AnimatedVibratingTable;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory.Info;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import javax.annotation.ParametersAreNonnullByDefault;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

@ParametersAreNonnullByDefault
public class UnpackingCategory extends CreateRecipeCategory<CraftingRecipe> {
   private final AnimatedVibratingTable table = new AnimatedVibratingTable();

   public UnpackingCategory(Info<CraftingRecipe> info) {
      super(info);
   }

   public void setRecipe(IRecipeLayoutBuilder builder, CraftingRecipe recipe, IFocusGroup focuses) {
      builder.addSlot(RecipeIngredientRole.INPUT, 15, 9).setBackground(getRenderedSlot(), -1, -1).addIngredients((Ingredient)recipe.getIngredients().get(0));
      ProcessingOutput result = new ProcessingOutput(recipe.getResultItem(RegistryAccess.EMPTY).copy(), 1.0F);
      ((IRecipeSlotBuilder)builder.addSlot(RecipeIngredientRole.OUTPUT, 139, 27).setBackground(getRenderedSlot(result), -1, -1).addItemStack(result.getStack()))
         .addRichTooltipCallback(addStochasticTooltip(result));
   }

   public void draw(CraftingRecipe recipe, IRecipeSlotsView iRecipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
      AllGuiTextures.JEI_ARROW.render(graphics, 85, 32);
      AllGuiTextures.JEI_DOWN_ARROW.render(graphics, 43, 4);
      AllGuiTextures.JEI_SHADOW.render(graphics, 31, 48);
      this.table.draw(graphics, 48, 35);
   }

   public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CraftingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
      if (mouseX > 39.0 && mouseX < 73.0 && mouseY > 19.0 && mouseY < 57.0) {
         int duration = 100;
         tooltip.add(Component.translatable("vintageimprovements.jei.text.processing_duration", new Object[]{duration}));
      }
   }
}
