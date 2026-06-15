package com.negodya1.vintageimprovements.compat.jei.category.animations;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintagePartialModels;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

public class AnimatedVacuumChamber extends AnimatedKinetics {

   public void draw(GuiGraphics graphics, int xOffset, int yOffset, boolean mode) {
      int scale = 23;
      this.draw(graphics, xOffset, yOffset);
      PoseStack matrixStack = graphics.pose();
      matrixStack.pushPose();
      matrixStack.translate((float)xOffset, (float)yOffset, 200.0F);
      matrixStack.mulPose(Axis.XP.rotationDegrees(-15.5F));
      matrixStack.mulPose(Axis.YP.rotationDegrees(22.5F));
      if (!mode) {
         this.blockElement(VintagePartialModels.VACUUM_CHAMBER_ARROWS).atLocal(0.0, 0.0, 0.0).scale((double)scale).render(graphics);
      } else {
         this.blockElement(VintagePartialModels.VACUUM_CHAMBER_ARROWS)
            .atLocal(0.0, 0.0, 0.0)
            .rotateBlock(0.0, 0.0, 180.0)
            .scale((double)scale)
            .render(graphics);
      }

      matrixStack.popPose();
   }

   public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
      PoseStack matrixStack = graphics.pose();
      matrixStack.pushPose();
      matrixStack.translate((float)xOffset, (float)yOffset, 200.0F);
      matrixStack.mulPose(Axis.XP.rotationDegrees(-15.5F));
      matrixStack.mulPose(Axis.YP.rotationDegrees(22.5F));
      int scale = 23;
      this.blockElement(VintagePartialModels.VACUUM_COG)
         .rotateBlock(0.0, (double)(getCurrentAngle() * 2.0F), 0.0)
         .atLocal(0.0, 0.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      this.blockElement(VintageBlocks.VACUUM_CHAMBER.getDefaultState()).atLocal(0.0, 0.0, 0.0).scale((double)scale).render(graphics);
      float animation = (Mth.sin(AnimationTickHolder.getRenderTime() / 32.0F) + 1.0F) / 5.0F + 0.5F;
      animation = Mth.clamp(animation, 0.0F, 0.7F);
      this.blockElement(VintagePartialModels.VACUUM_PIPE).atLocal(0.0, (double)animation, 0.0).scale((double)scale).render(graphics);
      this.blockElement(AllBlocks.BASIN.getDefaultState()).atLocal(0.0, 1.65, 0.0).scale((double)scale).render(graphics);
      matrixStack.popPose();
   }
}
