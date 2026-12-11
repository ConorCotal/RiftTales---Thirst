package thirst.mcreator.rifttalesthirst.procedures;

import thirst.mcreator.rifttalesthirst.network.RifttalesThirstModVariables;
import thirst.mcreator.rifttalesthirst.item.WaterskinData;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;

public class WaterskinPlayerFinishesUsingItemProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double water_amount = 0;
		water_amount = WaterskinData.getWaterAmount(itemstack);
		if (water_amount != 0) {
			{
				var _playerVars = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElse(null);
				if (_playerVars != null) {
					_playerVars.Hydration = 4 + entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).Hydration;
					_playerVars.markSyncDirty();
				}
			}
			if (!world.isClientSide()) {
				WaterskinData.decreaseDurability(itemstack);
			}
			if (entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).Hydration > 20) {
				{
					var _playerVars = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElse(null);
					if (_playerVars != null) {
						_playerVars.Hydration = 20;
						_playerVars.markSyncDirty();
					}
				}
			}
		}
	}
}