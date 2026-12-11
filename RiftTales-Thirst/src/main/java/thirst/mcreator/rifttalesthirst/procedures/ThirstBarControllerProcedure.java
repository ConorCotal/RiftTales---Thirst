package thirst.mcreator.rifttalesthirst.procedures;

import thirst.mcreator.rifttalesthirst.network.RifttalesThirstModVariables;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class ThirstBarControllerProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player);
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		double currentExhaustion = 0;
		double currentSaturation = 0;
		double lastExhaustion = 0;
		double hydration = 0;
		double deltaExhaustion = 0;
		if (entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).HydrationEnabled) {
			if (entity instanceof Player _player && !_player.level().isClientSide()) {
				currentExhaustion = _player.getFoodData().getExhaustionLevel();
				currentSaturation = _player.getFoodData().getSaturationLevel();
				lastExhaustion = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).LastExhaustion;
				hydration = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).Hydration;
				deltaExhaustion = 0;
				if (currentExhaustion >= lastExhaustion) {
					deltaExhaustion = currentExhaustion - lastExhaustion;
				} else {
					deltaExhaustion = (4 - lastExhaustion) + currentExhaustion;
				}
				if (deltaExhaustion > 0) {
					if (currentSaturation > 0) {
						hydration = hydration - deltaExhaustion * 0.1;
					} else {
						hydration = hydration - deltaExhaustion * 0.25;
					}
					if (hydration < 0) {
						hydration = 0;
					}
				}
				{
					var _playerVars = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElse(null);
					if (_playerVars != null) {
						_playerVars.Hydration = hydration;
						_playerVars.LastExhaustion = currentExhaustion;
						_playerVars.markSyncDirty();
					}
				}
			}
		} else {
			{
				var _playerVars = entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElse(null);
				if (_playerVars != null) {
					_playerVars.Hydration = 20;
					_playerVars.LastExhaustion = 0;
					_playerVars.markSyncDirty();
				}
			}
		}
	}
}