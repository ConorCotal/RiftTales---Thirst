package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;

import thirst.mcreator.rifttalesthirst.util.HydrationRegeneration;

@Mixin(FoodData.class)
public abstract class HydrationMixin {
	@Redirect(
		method = "tick",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/player/Player;heal(F)V",
			ordinal = 0
		)
	)
	private void rifttalesThirst$gateSaturatedRegeneration(Player player, float amount) {
		HydrationRegeneration.healIfHydrated(player, amount);
	}

	@Redirect(
		method = "tick",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/player/Player;heal(F)V",
			ordinal = 1
		)
	)
	private void rifttalesThirst$gateFoodRegeneration(Player player, float amount) {
		HydrationRegeneration.healIfHydrated(player, amount);
	}
}
