package thirst.mcreator.rifttalesthirst.util;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import thirst.mcreator.rifttalesthirst.block.PotHangerBlock;

public final class PotHangerSelectionGeometry {
	private static final double EPSILON = 1.0E-7D;
	private static final List<ModelBox> HANGER_BOXES = List.of(
			box(-6, 13, 6, 22, 16, 9, -4, 14, 8, 45),
			box(-4, -16, -2, -1, 18, 2, -3, -14, 3, 22.5),
			box(-5, -16, 14, -2, 18, 18, -4, -14, 13, -22.5),
			box(17, -16, -2, 20, 18, 2, 18, -14, 3, 22.5),
			box(18, -16, 14, 21, 18, 18, 19, -14, 13, -22.5),
			box(-5.25, 3, 5, -0.75, 9, 11),
			box(16.75, 3, 5, 21.25, 9, 11));
	private static final List<ModelBox> POT_PARTS = List.of(
			box(3, -4, 3, 13, 3, 13),
			box(13, -3, 3, 14, 7, 13),
			box(3, -3, 13, 13, 7, 14),
			box(2, -3, 3, 3, 7, 13),
			box(3, -3, 2, 13, 7, 3),
			box(3, 7, 2.5, 13, 18, 2.5, 8, 7, 2.5, 22.5),
			box(3, 7, 13.5, 13, 18, 13.5, 8, 7, 13.5, -22.5),
			box(3, 17.2, 6.65, 13, 17.2, 9.35));
	private static final List<ModelBox> POT_BOXES = combine(HANGER_BOXES, POT_PARTS);
	private static final List<ModelBox> POT_BOXES_WITH_FLUID_4 = withFluidSurface(4.0D);
	private static final List<ModelBox> POT_BOXES_WITH_FLUID_5 = withFluidSurface(5.0D);
	private static final List<ModelBox> POT_BOXES_WITH_FLUID_6 = withFluidSurface(6.0D);

	private PotHangerSelectionGeometry() {
	}

	public static List<ModelBox> getBoxes(BlockState state) {
		int potState = state.getValue(PotHangerBlock.HANGING_POT_STATE);
		return switch (potState) {
			case 1 -> POT_BOXES;
			case 2 -> POT_BOXES_WITH_FLUID_4;
			case 3 -> POT_BOXES_WITH_FLUID_5;
			case 4 -> POT_BOXES_WITH_FLUID_6;
			default -> HANGER_BOXES;
		};
	}

	public static BlockHitResult clip(Vec3 from, Vec3 to, BlockPos pos, BlockState state) {
		Direction facing = state.getValue(PotHangerBlock.FACING);
		Vec3 localFrom = toModelSpace(from, pos, facing);
		Vec3 localTo = toModelSpace(to, pos, facing);

		double closestT = Double.POSITIVE_INFINITY;
		Direction closestFace = null;
		for (ModelBox box : getBoxes(state)) {
			Vec3 rayFrom = inverseRotateX(localFrom, box);
			Vec3 rayTo = inverseRotateX(localTo, box);
			RayIntersection hit = intersect(rayFrom, rayTo, box);
			if (hit != null && hit.t() < closestT) {
				closestT = hit.t();
				closestFace = toWorldDirection(hit.face(), box.xRotation(), facing);
			}
		}

		if (closestFace == null)
			return null;
		Vec3 hitLocation = from.add(to.subtract(from).scale(closestT));
		return new BlockHitResult(hitLocation, closestFace, pos, false);
	}

	public static double findFloorY(BlockGetter world, BlockPos pos) {
		for (int y = pos.getY() - 1; y >= world.getMinBuildHeight(); y--) {
			BlockPos floorPos = new BlockPos(pos.getX(), y, pos.getZ());
			BlockState floorState = world.getBlockState(floorPos);
			if (floorState.isFaceSturdy(world, floorPos, Direction.UP)) {
				VoxelShape floorShape = floorState.getCollisionShape(world, floorPos);
				if (!floorShape.isEmpty())
					return y + floorShape.max(Direction.Axis.Y);
			}
		}
		return Double.NaN;
	}

	private static Vec3 toModelSpace(Vec3 point, BlockPos pos, Direction facing) {
		double x = (point.x - pos.getX()) * 16.0D;
		double y = (point.y - pos.getY()) * 16.0D;
		double z = (point.z - pos.getZ()) * 16.0D;
		return switch (facing) {
			case EAST -> new Vec3(z, y, 16.0D - x);
			case SOUTH -> new Vec3(16.0D - x, y, 16.0D - z);
			case WEST -> new Vec3(16.0D - z, y, x);
			default -> new Vec3(x, y, z);
		};
	}

	private static Vec3 inverseRotateX(Vec3 point, ModelBox box) {
		double radians = Math.toRadians(box.xRotation());
		double cos = Math.cos(radians);
		double sin = Math.sin(radians);
		double y = point.y - box.originY();
		double z = point.z - box.originZ();
		return new Vec3(point.x,
				box.originY() + y * cos + z * sin,
				box.originZ() - y * sin + z * cos);
	}

	private static Direction toWorldDirection(Direction face, double xRotation, Direction facing) {
		double radians = Math.toRadians(xRotation);
		double y = face.getStepY();
		double z = face.getStepZ();
		double rotatedY = y * Math.cos(radians) - z * Math.sin(radians);
		double rotatedZ = y * Math.sin(radians) + z * Math.cos(radians);
		double x = face.getStepX();
		double worldX;
		double worldZ;
		switch (facing) {
			case EAST -> {
				worldX = -rotatedZ;
				worldZ = x;
			}
			case SOUTH -> {
				worldX = -x;
				worldZ = -rotatedZ;
			}
			case WEST -> {
				worldX = rotatedZ;
				worldZ = -x;
			}
			default -> {
				worldX = x;
				worldZ = rotatedZ;
			}
		}
		return Direction.getNearest((float) worldX, (float) rotatedY, (float) worldZ);
	}

	private static RayIntersection intersect(Vec3 from, Vec3 to, ModelBox box) {
		double[] start = { from.x, from.y, from.z };
		double[] delta = { to.x - from.x, to.y - from.y, to.z - from.z };
		double[] min = { box.minX(), box.minY(), box.minZ() };
		double[] max = { box.maxX(), box.maxY(), box.maxZ() };
		Direction[] minFaces = { Direction.WEST, Direction.DOWN, Direction.NORTH };
		Direction[] maxFaces = { Direction.EAST, Direction.UP, Direction.SOUTH };
		double entry = 0.0D;
		double exit = 1.0D;
		Direction entryFace = null;
		Direction exitFace = null;

		for (int axis = 0; axis < 3; axis++) {
			if (Math.abs(delta[axis]) < EPSILON) {
				if (start[axis] < min[axis] - EPSILON || start[axis] > max[axis] + EPSILON)
					return null;
				continue;
			}

			double near = (min[axis] - start[axis]) / delta[axis];
			double far = (max[axis] - start[axis]) / delta[axis];
			Direction nearFace = minFaces[axis];
			Direction farFace = maxFaces[axis];
			if (near > far) {
				double swap = near;
				near = far;
				far = swap;
				Direction faceSwap = nearFace;
				nearFace = farFace;
				farFace = faceSwap;
			}
			if (near > entry) {
				entry = near;
				entryFace = nearFace;
			}
			if (far < exit) {
				exit = far;
				exitFace = farFace;
			}
			if (entry > exit)
				return null;
		}

		if (exit < 0.0D || entry > 1.0D)
			return null;
		return entryFace != null ? new RayIntersection(entry, entryFace) : new RayIntersection(exit, exitFace);
	}

	private static ModelBox box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
		return box(minX, minY, minZ, maxX, maxY, maxZ, 0.0D, 0.0D, 0.0D, 0.0D);
	}

	private static ModelBox box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ,
			double originX, double originY, double originZ, double xRotation) {
		return new ModelBox(minX, minY, minZ, maxX, maxY, maxZ, originX, originY, originZ, xRotation);
	}

	private static List<ModelBox> withFluidSurface(double height) {
		List<ModelBox> boxes = new ArrayList<>(POT_BOXES.size() + 1);
		boxes.addAll(POT_BOXES);
		boxes.add(box(3, height, 3, 13, height, 13));
		return List.copyOf(boxes);
	}

	private static List<ModelBox> combine(List<ModelBox> first, List<ModelBox> second) {
		List<ModelBox> boxes = new ArrayList<>(first.size() + second.size());
		boxes.addAll(first);
		boxes.addAll(second);
		return List.copyOf(boxes);
	}

	public record ModelBox(double minX, double minY, double minZ, double maxX, double maxY, double maxZ,
			double originX, double originY, double originZ, double xRotation) {
	}

	private record RayIntersection(double t, Direction face) {
	}
}
