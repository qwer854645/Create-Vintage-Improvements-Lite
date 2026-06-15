package com.negodya1.vintageimprovements.compat.jei.category;

import com.negodya1.vintageimprovements.compat.jei.category.animations.AnimatedGrinder;
import com.negodya1.vintageimprovements.foundation.gui.VintageGuiTextures;
import com.negodya1.vintageimprovements.infrastructure.config.VintageConfig;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory.Info;
import com.simibubi.create.content.equipment.sandPaper.SandPaperPolishingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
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
public class GrinderSandpaperPolishingCategory extends CreateRecipeCategory<SandPaperPolishingRecipe> {
   private final AnimatedGrinder grinder = new AnimatedGrinder();

   public GrinderSandpaperPolishingCategory(Info<SandPaperPolishingRecipe> info) {
      super(info);
   }

   public void setRecipe(IRecipeLayoutBuilder builder, SandPaperPolishingRecipe recipe, IFocusGroup focuses) {
      builder.addSlot(RecipeIngredientRole.INPUT, 44, 5).setBackground(getRenderedSlot(), -1, -1).addIngredients((Ingredient)recipe.getIngredients().get(0));
      List<ProcessingOutput> results = recipe.getRollableResults();
      int i = 0;

      for (ProcessingOutput output : results) {
         int xOffset = i % 2 == 0 ? 0 : 19;
         int yOffset = i / 2 * -19;
         ((IRecipeSlotBuilder)builder.addSlot(RecipeIngredientRole.OUTPUT, 118 + xOffset, 48 + yOffset)
               .setBackground(getRenderedSlot(output), -1, -1)
               .addItemStack(output.getStack()))
            .addRichTooltipCallback(addStochasticTooltip(output));
         i++;
      }
   }

   public void draw(SandPaperPolishingRecipe recipe, IRecipeSlotsView iRecipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
      AllGuiTextures.JEI_DOWN_ARROW.render(graphics, 70, 6);
      AllGuiTextures.JEI_SHADOW.render(graphics, 55, 55);
      this.grinder.draw(graphics, 72, 42);
      int speedLimits = (Integer)VintageConfig.server().recipes.speedLimitsForSandpaperPolishingRecipes.get();
      switch (speedLimits) {
         case 1:
            graphics.drawCenteredString(
               Minecraft.getInstance().font,
               Component.translatable("vintageimprovements.jei.text.required_speed")
                  .append(" ")
                  .append(Component.translatable("vintageimprovements.jei.text.low")),
               88,
               75,
               65280
            );
            break;
         case 2:
            graphics.drawCenteredString(
               Minecraft.getInstance().font,
               Component.translatable("vintageimprovements.jei.text.required_speed")
                  .append(" ")
                  .append(Component.translatable("vintageimprovements.jei.text.medium")),
               88,
               75,
               16776960
            );
            break;
         case 3:
            graphics.drawCenteredString(
               Minecraft.getInstance().font,
               Component.translatable("vintageimprovements.jei.text.required_speed")
                  .append(" ")
                  .append(Component.translatable("vintageimprovements.jei.text.high")),
               88,
               75,
               16711680
            );
            break;
         default:
            graphics.drawCenteredString(
               Minecraft.getInstance().font,
               Component.translatable("vintageimprovements.jei.text.required_speed")
                  .append(" ")
                  .append(Component.translatable("vintageimprovements.jei.text.any")),
               88,
               75,
               16777215
            );
      }

      if ((Boolean)VintageConfig.server().recipes.destroyOnWrongGrinderSpeed.get()) {
         VintageGuiTextures.JEI_FRAGILE.render(graphics, 2, 62);
         if (mouseX >= 2.0 && mouseX <= 15.0 && mouseY >= 62.0 && mouseY <= 85.0) {
            graphics.renderTooltip(Minecraft.getInstance().font, Component.translatable("vintageimprovements.jei.text.fragile"), (int)mouseX, (int)mouseY);
         }
      }
   }

   public void getTooltip(
      ITooltipBuilder tooltip, RecipeHolder<SandPaperPolishingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY
   ) {
      if (mouseX > 63.0 && mouseX < 97.0 && mouseY > 33.0 && mouseY < 64.0) {
         int duration = 50;
         tooltip.add(Component.translatable("vintageimprovements.jei.text.processing_duration", new Object[]{duration}));
      }
   }
}
