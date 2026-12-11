package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;

import thirst.mcreator.rifttalesthirst.block.PotHangerBlock;
import thirst.mcreator.rifttalesthirst.util.PotHangerSelectionGeometry;
import thirst.mcreator.rifttalesthirst.util.PotHangerSelectionGeometry.ModelBox;

@Mixin(LevelRenderer.class)
public abstract class PotHangerOutlineMixin {
	@Inject(method = "renderHitOutline", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$renderSlopedOutline(PoseStack poseStack, VertexConsumer consumer, Entity entity,
			double cameraX, double cameraY, double cameraZ, BlockPos pos, BlockState state, CallbackInfo ci) {
		if (!(state.getBlock() instanceof PotHangerBlock))
			return;

		ci.cancel();
		Direction facing = state.getValue(PotHangerBlock.FACING);
		float yRotation = switch (facing) {
			case EAST -> -90.0F;
			case SOUTH -> -180.0F;
			case WEST -> -270.0F;
			default -> 0.0F;
		};

		poseStack.pushPose();
		poseStack.translate(pos.getX() - cameraX, pos.getY() - cameraY, pos.getZ() - cameraZ);
		poseStack.translate(0.5D, 0.5D, 0.5D);
		poseStack.mulPose(Axis.YP.rotationDegrees(yRotation));
		poseStack.translate(-0.5D, -0.5D, -0.5D);

		for (ModelBox box : PotHangerSelectionGeometry.getBoxes(state)) {
			poseStack.pushPose();
			poseStack.translate(box.originX() / 16.0D, box.originY() / 16.0D, box.originZ() / 16.0D);
			poseStack.mulPose(Axis.XP.rotationDegrees((float) box.xRotation()));
			poseStack.translate(-box.originX() / 16.0D, -box.originY() / 16.0D, -box.originZ() / 16.0D);
			LevelRenderer.renderLineBox(poseStack, consumer,
					box.minX() / 16.0D, box.minY() / 16.0D, box.minZ() / 16.0D,
					box.maxX() / 16.0D, box.maxY() / 16.0D, box.maxZ() / 16.0D,
					0.0F, 0.0F, 0.0F, 0.4F);
			poseStack.popPose();
		}

		poseStack.popPose();
	}
}
