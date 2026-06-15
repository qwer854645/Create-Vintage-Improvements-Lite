package com.negodya1.vintageimprovements.compat.jei.category.animations;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.negodya1.vintageimprovements.VintageBlocks;
import com.negodya1.vintageimprovements.VintagePartialModels;
import com.negodya1.vintageimprovements.content.kinetics.grinder.GrinderBlock;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

public class AnimatedVibratingTable extends AnimatedKinetics {

   public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
      PoseStack matrixStack = graphics.pose();
      matrixStack.pushPose();
      matrixStack.translate((float)xOffset, (float)yOffset, 0.0F);
      matrixStack.translate(0.0F, 0.0F, 200.0F);
      matrixStack.translate(2.0F, 22.0F, 0.0F);
      matrixStack.mulPose(Axis.XP.rotationDegrees(-15.5F));
      matrixStack.mulPose(Axis.YP.rotationDegrees(112.5F));
      int scale = 25;
      this.blockElement(this.shaft(net.minecraft.core.Direction.Axis.X))
         .rotateBlock((double)(-getCurrentAngle()), 0.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      this.blockElement((BlockState)VintageBlocks.VIBRATING_TABLE.getDefaultState().setValue(GrinderBlock.HORIZONTAL_FACING, Direction.WEST))
         .rotateBlock(0.0, 0.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      float animation = Mth.abs(Mth.sin(AnimationTickHolder.getRenderTime())) * 3.0F / 16.0F;
      this.blockElement(VintagePartialModels.VIBRATING_TABLE)
         .atLocal(0.0, (double)(-animation), 0.0)
         .rotateBlock(0.0, 90.0, 0.0)
         .scale((double)scale)
         .render(graphics);
      matrixStack.popPose();
   }
}
