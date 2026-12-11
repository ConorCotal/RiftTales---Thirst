package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import thirst.mcreator.rifttalesthirst.item.WaterskinData;
import thirst.mcreator.rifttalesthirst.item.WaterskinItem;

@Mixin(Item.class)
public abstract class ItemMixin {
	@Inject(method = "isBarVisible", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$alwaysShowWaterskinBar(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if ((Object) this instanceof WaterskinItem)
			cir.setReturnValue(true);
	}

	@Inject(method = "getBarWidth", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$showWaterskinWaterLevel(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
		if ((Object) this instanceof WaterskinItem) {
			int amount = WaterskinData.getWaterAmount(stack);
			cir.setReturnValue((int) Math.ceil(amount * 13.0 / WaterskinData.CAPACITY));
		}
	}

	@Inject(method = "getBarColor", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$showWaterskinWaterType(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
		if ((Object) this instanceof WaterskinItem) {
			int color = switch (WaterskinData.getWaterType(stack)) {
				case DIRTY -> 0x8B6B32;
				case BOILED -> 0x3AA7FF;
				case EMPTY -> 0x555555;
			};
			cir.setReturnValue(color);
		}
	}
}
