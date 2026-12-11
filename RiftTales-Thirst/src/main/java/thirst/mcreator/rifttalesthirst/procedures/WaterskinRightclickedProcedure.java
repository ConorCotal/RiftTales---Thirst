package thirst.mcreator.rifttalesthirst.procedures;

import thirst.mcreator.rifttalesthirst.item.WaterskinUseControl;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class WaterskinRightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double target_x = 0;
		double target_y = 0;
		double target_z = 0;
		WaterskinUseControl.prepareTarget(entity);
		target_x = WaterskinUseControl.getTargetX();
		target_y = WaterskinUseControl.getTargetY();
		target_z = WaterskinUseControl.getTargetZ();
		if (entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.WATER, entity)).getType() == HitResult.Type.BLOCK
				&& ((world.getFluidState(BlockPos.containing(target_x, target_y, target_z)).createLegacyBlock()).getBlock() == Blocks.WATER
						|| (world.getBlockState(BlockPos.containing(target_x, target_y, target_z))).getBlock() == Blocks.WATER_CAULDRON)) {
			WaterskinUseControl.refillDirty(entity, itemstack);
		} else {
			WaterskinUseControl.allowDrinking(itemstack);
		}
	}
}