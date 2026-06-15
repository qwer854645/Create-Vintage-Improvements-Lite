package com.negodya1.vintageimprovements.compat.jei.category.assemblies;

import com.mojang.blaze3d.vertex.PoseStack;
import com.negodya1.vintageimprovements.compat.jei.category.animations.AnimatedGrinder;
import com.negodya1.vintageimprovements.content.kinetics.grinder.PolishingRecipe;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.sequenced.SequencedRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class AssemblyPolishing extends SequencedAssemblySubCategory {
   AnimatedGrinder grinder = new AnimatedGrinder();

   public AssemblyPolishing() {
      super(25);
   }

   public void draw(SequencedRecipe<?> recipe, GuiGraphics graphics, double mouseX, double mouseY, int index) {
      PoseStack ms = graphics.pose();
      ms.pushPose();
      ms.translate(0.0F, 51.5F, 0.0F);
      ms.scale(0.6F, 0.6F, 0.6F);
      this.grinder.draw(graphics, this.getWidth() / 2, 30);
      ms.popPose();
      if (recipe.getRecipe() instanceof PolishingRecipe polishing) {
         Font font = Minecraft.getInstance().font;
         ms.pushPose();
         switch (polishing.getSpeedLimits()) {
            case 1:
               graphics.drawString(font, Component.literal("\u2588\u2591\u2591"), 0, 52, 65280, false);
               break;
            case 2:
               graphics.drawString(font, Component.literal("\u2588\u2588\u2591"), 0, 52, 16776960, false);
               break;
            case 3:
               graphics.drawString(font, Component.literal("\u2588\u2588\u2588"), 0, 52, 16711680, false);
               break;
            default:
               graphics.drawString(font, Component.literal("\u2591\u2591\u2591"), 0, 52, 16777215, false);
         }

         ms.popPose();
      }
   }
}
