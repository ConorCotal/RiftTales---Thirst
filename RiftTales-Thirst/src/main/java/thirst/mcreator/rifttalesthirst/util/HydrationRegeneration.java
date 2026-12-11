package thirst.mcreator.rifttalesthirst.util;

import net.minecraft.world.entity.player.Player;

import thirst.mcreator.rifttalesthirst.network.RifttalesThirstModVariables;

public final class HydrationRegeneration {
	private HydrationRegeneration() {
	}

	public static void healIfHydrated(Player player, float amount) {
		double hydration = player.getCapability(RifttalesThirstModVariables.PLAYER_VARIABLES)
				.orElseGet(RifttalesThirstModVariables.PlayerVariables::new).Hydration;
		if (hydration > 0)
			player.heal(amount);
	}
}
