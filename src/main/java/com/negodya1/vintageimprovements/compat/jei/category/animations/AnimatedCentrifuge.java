package com.negodya1.vintageimprovements.compat.jei.category.animations;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintagePartialModels;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.Vec3;

public class AnimatedCentrifuge extends AnimatedKinetics {

   public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
      PoseStack matrixStack = graphics.pose();
      matrixStack.pushPose();
      matrixStack.translate((float)xOffset, (float)yOffset, 0.0F);
      matrixStack.translate(0.0F, 0.0F, 200.0F);
      matrixStack.translate(2.0F, 22.0F, 0.0F);
      matrixStack.mulPose(Axis.XP.rotationDegrees(-15.5F));
      matrixStack.mulPose(Axis.YP.rotationDegrees(112.5F));
      int scale = 25;
      this.blockElement(this.shaft(net.minecraft.core.Direction.Axis.Y)).rotateBlock(0.0, (double)getCurrentAngle(), 0.0).scale((double)scale).render(graphics);
      this.blockElement(VintageBlocks.CENTRIFUGE.getDefaultState()).rotateBlock(0.0, 0.0, 0.0).scale((double)scale).render(graphics);
      this.blockElement(VintagePartialModels.CENTRIFUGE_BEAMS).rotateBlock(0.0, (double)getCurrentAngle(), 0.0).scale((double)scale).render(graphics);
      this.blockElement(VintagePartialModels.BASIN)
         .rotateBlock(0.0, (double)getCurrentAngle(), 0.0)
         .withRotationOffset(new Vec3(2.25, 0.0, 0.5))
         .atLocal(-1.75, 0.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      this.blockElement(VintagePartialModels.BASIN)
         .rotateBlock(0.0, (double)getCurrentAngle(), 0.0)
         .withRotationOffset(new Vec3(-1.25, 0.0, 0.5))
         .atLocal(1.75, 0.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      this.blockElement(VintagePartialModels.BASIN)
         .rotateBlock(0.0, (double)getCurrentAngle(), 0.0)
         .withRotationOffset(new Vec3(0.5, 0.0, 2.25))
         .atLocal(0.0, 0.0, -1.75)
         .scale((double)scale)
         .render(graphics);
      this.blockElement(VintagePartialModels.BASIN)
         .rotateBlock(0.0, (double)getCurrentAngle(), 0.0)
         .withRotationOffset(new Vec3(0.5, 0.0, -1.25))
         .atLocal(0.0, 0.0, 1.75)
         .scale((double)scale)
         .render(graphics);
      matrixStack.popPose();
   }
}
