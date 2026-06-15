package com.negodya1.vintageimprovements.compat.jei.category.assemblies;

import com.mojang.blaze3d.vertex.PoseStack;
import com.negodya1.vintageimprovements.compat.jei.category.animations.AnimatedVibratingTable;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.sequenced.SequencedRecipe;
import net.minecraft.client.gui.GuiGraphics;

public class AssemblyVibrating extends SequencedAssemblySubCategory {
   AnimatedVibratingTable table = new AnimatedVibratingTable();

   public AssemblyVibrating() {
      super(25);
   }

   public void draw(SequencedRecipe<?> recipe, GuiGraphics graphics, double mouseX, double mouseY, int index) {
      PoseStack ms = graphics.pose();
      ms.pushPose();
      ms.translate(0.0F, 51.5F, 0.0F);
      ms.scale(0.6F, 0.6F, 0.6F);
      this.table.draw(graphics, this.getWidth() / 2, 30);
      ms.popPose();
   }
}
