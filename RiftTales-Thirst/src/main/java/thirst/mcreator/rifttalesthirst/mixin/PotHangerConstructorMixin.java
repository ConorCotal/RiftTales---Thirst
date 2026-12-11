package thirst.mcreator.rifttalesthirst.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import thirst.mcreator.rifttalesthirst.block.PotHangerBlock;

@Mixin(PotHangerBlock.class)
public abstract class PotHangerConstructorMixin {
	@ModifyArg(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/Block;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"
		),
		index = 0
	)
	private static BlockBehaviour.Properties rifttalesThirst$enableDynamicCollision(BlockBehaviour.Properties properties) {
		return properties.dynamicShape();
	}
}
