package thirst.mcreator.rifttalesthirst.procedures;

import thirst.mcreator.rifttalesthirst.network.RifttalesThirstModVariables;

import net.minecraft.world.entity.Entity;

public class ThirstBarOverlayControllerProcedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		return entity.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES).orElseGet(RifttalesThirstModVariables.PlayerVariables::new).Hydration;
	}
}