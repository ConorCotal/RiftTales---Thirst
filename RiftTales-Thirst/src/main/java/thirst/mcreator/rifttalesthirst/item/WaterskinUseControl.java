package thirst.mcreator.rifttalesthirst.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class WaterskinUseControl {
	private static final ThreadLocal<UseDecision> USE_DECISION = new ThreadLocal<>();
	private static final ThreadLocal<BlockPos> TARGET_BLOCK = new ThreadLocal<>();

	private WaterskinUseControl() {
	}

	public enum UseDecision {
		DRINK,
		REFILL,
		EMPTY
	}

	public static void prepareTarget(Entity entity) {
		if (entity == null) {
			TARGET_BLOCK.remove();
			return;
		}

		Vec3 start = entity.getEyePosition(1.0F);
		Vec3 end = start.add(entity.getViewVector(1.0F).scale(5.0D));
		HitResult hit = entity.level().clip(new ClipContext(start, end, ClipContext.Block.OUTLINE,
				ClipContext.Fluid.ANY, entity));

		if (hit.getType() == HitResult.Type.BLOCK)
			TARGET_BLOCK.set(((BlockHitResult) hit).getBlockPos());
		else
			TARGET_BLOCK.remove();
	}

	public static double getTargetX() {
		BlockPos target = TARGET_BLOCK.get();
		return target == null ? 0 : target.getX();
	}

	public static double getTargetY() {
		BlockPos target = TARGET_BLOCK.get();
		return target == null ? 0 : target.getY();
	}

	public static double getTargetZ() {
		BlockPos target = TARGET_BLOCK.get();
		return target == null ? 0 : target.getZ();
	}

	public static void refillDirty(Entity entity, ItemStack stack) {
		if (entity == null) {
			USE_DECISION.set(UseDecision.EMPTY);
			return;
		}

		if (!entity.level().isClientSide)
			WaterskinData.fillDirty(stack, WaterskinData.CAPACITY);
		USE_DECISION.set(UseDecision.REFILL);
	}

	public static void allowDrinking(ItemStack stack) {
		if (WaterskinData.getWaterAmount(stack) > 0)
			USE_DECISION.set(UseDecision.DRINK);
		else
			USE_DECISION.set(UseDecision.EMPTY);
	}

	public static UseDecision consumeUseDecision() {
		UseDecision decision = USE_DECISION.get();
		USE_DECISION.remove();
		return decision == null ? UseDecision.EMPTY : decision;
	}

	public static void reset() {
		USE_DECISION.remove();
		TARGET_BLOCK.remove();
	}
}
