package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import thirst.mcreator.rifttalesthirst.item.WaterskinData;
import thirst.mcreator.rifttalesthirst.item.WaterskinItem;
import thirst.mcreator.rifttalesthirst.item.WaterskinUseControl;
import thirst.mcreator.rifttalesthirst.procedures.WaterskinRightclickedProcedure;

@Mixin(WaterskinItem.class)
public abstract class WaterskinMixin {
	@Inject(method = "use", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$fillFromWater(Level world, Player player, InteractionHand hand,
			CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
		ItemStack stack = player.getItemInHand(hand);
		WaterskinUseControl.reset();
		try {
			WaterskinRightclickedProcedure.execute(world, player, stack);
			WaterskinUseControl.UseDecision decision = WaterskinUseControl.consumeUseDecision();
			if (decision == WaterskinUseControl.UseDecision.REFILL)
				cir.setReturnValue(InteractionResultHolder.sidedSuccess(stack, world.isClientSide));
			else if (decision == WaterskinUseControl.UseDecision.EMPTY)
				cir.setReturnValue(InteractionResultHolder.fail(stack));
		} finally {
			WaterskinUseControl.reset();
		}
	}

	@Inject(method = "getDrinkingSound", at = @At("HEAD"), cancellable = true)
	private void rifttalesThirst$playDrinkingSound(CallbackInfoReturnable<SoundEvent> cir) {
		cir.setReturnValue(SoundEvents.GENERIC_DRINK);
	}

	@ModifyArg(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/Item;<init>(Lnet/minecraft/world/item/Item$Properties;)V"
		),
		index = 0
	)
	private static Item.Properties rifttalesThirst$configureDurability(Item.Properties properties) {
		return properties.durability(WaterskinData.CAPACITY + 1);
	}
}
