package com.negodya1.vintageimprovements.content.kinetics.grinder;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;

import dev.engine_room.flywheel.lib.transform.TransformStack;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class GrinderFilterSlot extends ValueBoxTransform {

	@Override
	public Vec3 getLocalOffset(LevelAccessor levelAccessor, BlockPos blockPos, BlockState state) {
		int offset = 6;
		Direction facing = state.getValue(GrinderBlock.HORIZONTAL_FACING);
		if (facing.getAxis() == Direction.Axis.Z)
			return VecHelper.voxelSpace(8, 14.5f, 8 + (facing == Direction.SOUTH ? offset : -offset));
		return VecHelper.voxelSpace(8 + (facing == Direction.EAST ? offset : -offset), 14.5f, 8);
	}

	@Override
	public void rotate(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState, PoseStack poseStack) {
		Direction facing = blockState.getValue(GrinderBlock.HORIZONTAL_FACING);
		// Same convention as Create's SawFilterSlot: axis along X → +90°, positive-side offset → +180°.
		boolean alongX = facing.getAxis() == Direction.Axis.X;
		boolean flipped = facing == Direction.NORTH || facing == Direction.WEST;
		float yRot = (alongX ? 90 : 0) + (flipped ? 0 : 180);
		TransformStack.of(poseStack)
				.rotateYDegrees(yRot)
				.rotateXDegrees(90);
	}
}
