package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.world.entity.player.Player;

import thirst.mcreator.rifttalesthirst.util.HydrationRegeneration;

@Mixin(Player.class)
public abstract class PlayerHydrationMixin {
	@Redirect(
		method = "aiStep",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/player/Player;heal(F)V"
		)
	)
	private void rifttalesThirst$gatePeacefulRegeneration(Player player, float amount) {
		HydrationRegeneration.healIfHydrated(player, amount);
	}
}
