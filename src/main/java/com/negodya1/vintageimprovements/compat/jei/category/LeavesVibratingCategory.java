package com.negodya1.vintageimprovements.compat.jei.category;

import com.negodya1.vintageimprovements.compat.jei.category.animations.AnimatedVibratingTable;
import com.negodya1.vintageimprovements.content.kinetics.vibration.LeavesVibratingRecipe;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory.Info;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import javax.annotation.ParametersAreNonnullByDefault;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

@ParametersAreNonnullByDefault
public class LeavesVibratingCategory extends CreateRecipeCategory<LeavesVibratingRecipe> {
   private final AnimatedVibratingTable table = new AnimatedVibratingTable();

   public LeavesVibratingCategory(Info<LeavesVibratingRecipe> info) {
      super(info);
   }

   public void setRecipe(IRecipeLayoutBuilder builder, LeavesVibratingRecipe recipe, IFocusGroup focuses) {
      builder.addSlot(RecipeIngredientRole.INPUT, 15, 9).setBackground(getRenderedSlot(), -1, -1).addIngredients((Ingredient)recipe.getIngredients().get(0));
   }

   public void draw(LeavesVibratingRecipe recipe, IRecipeSlotsView iRecipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
      AllGuiTextures.JEI_DOWN_ARROW.render(graphics, 43, 4);
      AllGuiTextures.JEI_SHADOW.render(graphics, 31, 48);
      this.table.draw(graphics, 48, 35);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text1"), 87, 3, 16448250);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text2"), 87, 14, 16448250);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text3"), 87, 25, 16448250);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text4"), 87, 36, 16448250);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text5"), 87, 47, 16448250);
      graphics.drawString(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.leaves_vibrating.text6"), 87, 58, 16448250);
   }

   public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<LeavesVibratingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
      if (mouseX > 39.0 && mouseX < 73.0 && mouseY > 19.0 && mouseY < 57.0) {
         int duration = 100;
         tooltip.add(Component.translatable("vintageimprovements.jei.text.processing_duration", new Object[]{duration}));
      }
   }
}
