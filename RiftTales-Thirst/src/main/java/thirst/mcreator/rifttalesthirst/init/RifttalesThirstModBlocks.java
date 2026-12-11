/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package thirst.mcreator.rifttalesthirst.init;

import thirst.mcreator.rifttalesthirst.block.PotHangerBlock;
import thirst.mcreator.rifttalesthirst.block.PotBlock;
import thirst.mcreator.rifttalesthirst.block.FilterBlock;
import thirst.mcreator.rifttalesthirst.block.BowlBlockBlock;
import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public class RifttalesThirstModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, RifttalesThirstMod.MODID);
	public static final RegistryObject<Block> POT_HANGER;
	public static final RegistryObject<Block> POT;
	public static final RegistryObject<Block> BOWL_BLOCK;
	public static final RegistryObject<Block> FILTER;
	static {
		POT_HANGER = REGISTRY.register("pot_hanger", PotHangerBlock::new);
		POT = REGISTRY.register("pot", PotBlock::new);
		BOWL_BLOCK = REGISTRY.register("bowl_block", BowlBlockBlock::new);
		FILTER = REGISTRY.register("filter", FilterBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}