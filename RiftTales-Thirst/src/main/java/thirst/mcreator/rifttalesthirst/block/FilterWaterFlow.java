package thirst.mcreator.rifttalesthirst.block;

import thirst.mcreator.rifttalesthirst.block.entity.FilterTileEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class FilterWaterFlow {
	public static final int GLASS_BOTTLE_MB = 250;

	private static final String TOTAL_MB = "RiftTalesWaterTotalMb";
	private static final String START_TICK = "RiftTalesWaterStartTick";
	private static final String DURATION_TICKS = "RiftTalesWaterDurationTicks";
	private static final String DRAINED_MB = "RiftTalesWaterDrainedMb";
	private static final String PENDING_MB = "RiftTalesWaterPendingMb";

	private FilterWaterFlow() {
	}

	/** Starts a timed pour through a gravel-filled Filter. Any uncollected amount is discarded when the pour ends. Amounts are in millibuckets. */
	public static boolean startWaterPour(Level level, BlockPos pos, int amountMb, int durationTicks) {
		if (amountMb <= 0 || durationTicks <= 0)
			throw new IllegalArgumentException("Water amount and pour duration must be positive");
		if (level.isClientSide)
			return false;

		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return false;

		CompoundTag data = filter.getPersistentData();
		data.remove(PENDING_MB);
		data.putInt(TOTAL_MB, amountMb);
		data.putLong(START_TICK, level.getGameTime());
		data.putInt(DURATION_TICKS, durationTicks);
		data.putInt(DRAINED_MB, 0);
		filter.setChanged();
		BlockState state = level.getBlockState(pos);
		level.sendBlockUpdated(pos, state, state, 3);
		return true;
	}

	/** Returns the cumulative amount that has reached the funnel outlet so far. */
	public static int getPouredAmountMb(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return 0;
		return getProducedAmountMb(level, filter);
	}

	/** Returns output available during an active pour; uncollected water is lost when the pour ends. */
	public static int getAvailableFunnelOutputMb(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return 0;
		if (!isFunnelStreamActive(level, pos))
			return 0;
		CompoundTag data = filter.getPersistentData();
		return Math.max(0, getProducedAmountMb(level, filter) - data.getInt(DRAINED_MB));
	}

	/** Takes up to maxAmountMb from water already delivered to the funnel outlet. */
	public static int drainFunnelOutputMb(Level level, BlockPos pos, int maxAmountMb) {
		if (maxAmountMb <= 0)
			throw new IllegalArgumentException("Maximum drain amount must be positive");
		if (level.isClientSide)
			return 0;

		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return 0;
		if (!isFunnelStreamActive(level, pos))
			return 0;
		CompoundTag data = filter.getPersistentData();
		int drained = Math.min(maxAmountMb, Math.max(0, getProducedAmountMb(level, filter) - data.getInt(DRAINED_MB)));
		if (drained > 0) {
			data.putInt(DRAINED_MB, data.getInt(DRAINED_MB) + drained);
			filter.setChanged();
		}
		return drained;
	}

	/** Returns pour progress from 0.0 to 1.0. */
	public static float getPourProgress(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return 0.0F;
		CompoundTag data = filter.getPersistentData();
		int duration = data.getInt(DURATION_TICKS);
		if (duration <= 0 || data.getInt(TOTAL_MB) <= 0)
			return 0.0F;
		long elapsed = Math.max(0L, level.getGameTime() - data.getLong(START_TICK));
		return Math.min(1.0F, (float) elapsed / duration);
	}

	/** Returns whether the timed pour is still in progress. */
	public static boolean isPouring(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return false;
		CompoundTag data = filter.getPersistentData();
		int duration = data.getInt(DURATION_TICKS);
		return data.getInt(TOTAL_MB) > 0 && duration > 0 && level.getGameTime() - data.getLong(START_TICK) < duration;
	}

	/** Returns whether the delayed funnel stream is visible. It starts at half the configured duration and lasts one full duration. */
	public static boolean isFunnelStreamActive(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return false;
		CompoundTag data = filter.getPersistentData();
		int duration = data.getInt(DURATION_TICKS);
		if (duration <= 0 || data.getInt(TOTAL_MB) <= 0)
			return false;
		long elapsed = level.getGameTime() - data.getLong(START_TICK);
		return elapsed >= duration / 2L && elapsed < duration + duration / 2L;
	}

	/** Returns delayed funnel stream progress from 0.0 to 1.0. */
	public static float getFunnelStreamProgress(Level level, BlockPos pos) {
		FilterTileEntity filter = getGravelFilter(level, pos);
		if (filter == null)
			return 0.0F;
		CompoundTag data = filter.getPersistentData();
		int duration = data.getInt(DURATION_TICKS);
		if (duration <= 0)
			return 0.0F;
		long elapsed = level.getGameTime() - data.getLong(START_TICK) - duration / 2L;
		return Math.max(0.0F, Math.min(1.0F, (float) elapsed / duration));
	}

	private static int getProducedAmountMb(Level level, FilterTileEntity filter) {
		CompoundTag data = filter.getPersistentData();
		int total = data.getInt(TOTAL_MB);
		int duration = data.getInt(DURATION_TICKS);
		if (total <= 0 || duration <= 0)
			return 0;
		long elapsed = Math.max(0L, Math.min((long) duration, level.getGameTime() - data.getLong(START_TICK) - duration / 2L));
		return (int) ((double) total * elapsed / duration);
	}

	private static FilterTileEntity getGravelFilter(Level level, BlockPos pos) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (!(blockEntity instanceof FilterTileEntity filter))
			return null;
		BlockState state = level.getBlockState(pos);
		return state.hasProperty(FilterBlock.BLOCKSTATE) && state.getValue(FilterBlock.BLOCKSTATE) == 8 ? filter : null;
	}
}
