/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package thirst.mcreator.rifttalesthirst.init;

import thirst.mcreator.rifttalesthirst.block.entity.FilterTileEntity;
import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;

public class RifttalesThirstModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, RifttalesThirstMod.MODID);
	public static final RegistryObject<BlockEntityType<FilterTileEntity>> FILTER = register("filter", RifttalesThirstModBlocks.FILTER, FilterTileEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}