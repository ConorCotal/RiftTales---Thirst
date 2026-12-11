package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import thirst.mcreator.rifttalesthirst.block.PotHangerBlock;
import thirst.mcreator.rifttalesthirst.util.PotHangerSelectionGeometry;

@Mixin(PotHangerBlock.class)
public abstract class PotHangerShapeMixin {
	@Inject(method = "getShape", at = @At("RETURN"), cancellable = true)
	private void rifttalesThirst$replaceLegsWithSideSupports(BlockState state, BlockGetter world, BlockPos pos,
			CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
		if (world == null || pos == null)
			return;

		Direction facing = state.getValue(PotHangerBlock.FACING);
		VoxelShape shape = rifttalesThirst$horizontalBeam(facing);
		double floorY = PotHangerSelectionGeometry.findFloorY(world, pos) - pos.getY();
		boolean connectedToFloor = !Double.isNaN(floorY) && floorY < 9.0D / 16.0D;
		double minY = connectedToFloor ? floorY : 3.0D / 16.0D;
		double maxY = 9.0D / 16.0D;

		double[][] supports = {
				{ -5.25D, -0.75D, 5.0D, 11.0D },
				{ 16.75D, 21.25D, 5.0D, 11.0D }
		};
		for (double[] support : supports) {
			double minX = support[0];
			double maxX = support[1];
			double minZ = support[2];
			double maxZ = support[3];
			switch (facing) {
				case EAST -> {
					double oldMinX = minX;
					double oldMaxX = maxX;
					minX = 16.0D - maxZ;
					maxX = 16.0D - minZ;
					minZ = oldMinX;
					maxZ = oldMaxX;
				}
				case SOUTH -> {
					double oldMinX = minX;
					double oldMaxX = maxX;
					minX = 16.0D - oldMaxX;
					maxX = 16.0D - oldMinX;
					minZ = 16.0D - maxZ;
					maxZ = 16.0D - support[2];
				}
				case WEST -> {
					double oldMinX = minX;
					double oldMaxX = maxX;
					minX = support[2];
					maxX = support[3];
					minZ = 16.0D - oldMaxX;
					maxZ = 16.0D - oldMinX;
				}
				default -> {
				}
			}
			shape = Shapes.or(shape, Shapes.box(minX / 16.0D, minY, minZ / 16.0D,
					maxX / 16.0D, maxY, maxZ / 16.0D));
		}
		if (state.getValue(PotHangerBlock.HANGING_POT_STATE) > 0) {
			shape = Shapes.or(shape, Shapes.box(2.0D / 16.0D, -4.0D / 16.0D, 2.0D / 16.0D,
					14.0D / 16.0D, 7.0D / 16.0D, 14.0D / 16.0D));
		}
		cir.setReturnValue(shape);
	}

	@Unique
	private static VoxelShape rifttalesThirst$horizontalBeam(Direction facing) {
		return switch (facing) {
			case EAST -> Shapes.box(7.0D / 16.0D, 9.0D / 16.0D, -6.0D / 16.0D,
					10.0D / 16.0D, 12.0D / 16.0D, 22.0D / 16.0D);
			case SOUTH -> Shapes.box(-6.0D / 16.0D, 9.0D / 16.0D, 7.0D / 16.0D,
					22.0D / 16.0D, 12.0D / 16.0D, 10.0D / 16.0D);
			case WEST -> Shapes.box(6.0D / 16.0D, 9.0D / 16.0D, -6.0D / 16.0D,
					9.0D / 16.0D, 12.0D / 16.0D, 22.0D / 16.0D);
			default -> Shapes.box(-6.0D / 16.0D, 9.0D / 16.0D, 6.0D / 16.0D,
					22.0D / 16.0D, 12.0D / 16.0D, 9.0D / 16.0D);
		};
	}
}
