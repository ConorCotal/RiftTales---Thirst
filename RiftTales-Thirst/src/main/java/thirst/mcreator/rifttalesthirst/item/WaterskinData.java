package thirst.mcreator.rifttalesthirst.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public final class WaterskinData {
	public static final int CAPACITY = 4;
	public static final String WATER_AMOUNT_TAG = "WaterskinWaterAmount";
	public static final String WATER_TYPE_TAG = "WaterskinWaterType";

	private WaterskinData() {
	}

	public enum WaterType {
		EMPTY,
		DIRTY,
		BOILED
	}

	public static boolean fillDirty(ItemStack stack) {
		return fillDirty(stack, CAPACITY);
	}

	public static boolean fillDirty(ItemStack stack, int portions) {
		return fill(stack, WaterType.DIRTY, portions);
	}

	public static boolean fillBoiled(ItemStack stack) {
		return fillBoiled(stack, CAPACITY);
	}

	public static boolean fillBoiled(ItemStack stack, int portions) {
		return fill(stack, WaterType.BOILED, portions);
	}

	public static boolean fill(ItemStack stack, WaterType waterType) {
		return fill(stack, waterType, CAPACITY);
	}

	public static boolean fill(ItemStack stack, WaterType waterType, int portions) {
		if (!isWaterskin(stack) || waterType == WaterType.EMPTY || portions < 1 || portions > CAPACITY)
			return false;

		CompoundTag tag = stack.getOrCreateTag();
		tag.putInt(WATER_AMOUNT_TAG, portions);
		tag.putString(WATER_TYPE_TAG, waterType.name());
		stack.setDamageValue(CAPACITY - portions);
		return true;
	}

	public static int getWaterAmount(ItemStack stack) {
		if (!isWaterskin(stack) || !stack.hasTag())
			return 0;
		return Math.max(0, Math.min(CAPACITY, stack.getTag().getInt(WATER_AMOUNT_TAG)));
	}

	public static WaterType getWaterType(ItemStack stack) {
		if (getWaterAmount(stack) == 0 || !stack.hasTag())
			return WaterType.EMPTY;

		String type = stack.getTag().getString(WATER_TYPE_TAG);
		try {
			return WaterType.valueOf(type);
		} catch (IllegalArgumentException exception) {
			return WaterType.EMPTY;
		}
	}

	public static boolean decreaseDurability(ItemStack stack) {
		int amount = getWaterAmount(stack);
		if (amount == 0)
			return false;

		int remaining = amount - 1;
		CompoundTag tag = stack.getOrCreateTag();
		tag.putInt(WATER_AMOUNT_TAG, remaining);
		if (remaining == 0)
			tag.remove(WATER_TYPE_TAG);
		stack.setDamageValue(CAPACITY - remaining);
		return true;
	}

	public static boolean consumeOne(ItemStack stack) {
		return decreaseDurability(stack);
	}

	private static boolean isWaterskin(ItemStack stack) {
		return !stack.isEmpty() && stack.getItem() instanceof WaterskinItem;
	}
}
