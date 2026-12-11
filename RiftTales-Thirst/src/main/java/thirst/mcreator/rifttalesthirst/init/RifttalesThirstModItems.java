/*
*    MCreator note: This file will be REGENERATED on each build.
*/
package thirst.mcreator.rifttalesthirst.init;

import thirst.mcreator.rifttalesthirst.item.WaterskinItem;
import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public class RifttalesThirstModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, RifttalesThirstMod.MODID);
	public static final RegistryObject<Item> WATERSKIN;
	public static final RegistryObject<Item> POT_HANGER;
	public static final RegistryObject<Item> POT;
	public static final RegistryObject<Item> BOWL_BLOCK;
	static {
		WATERSKIN = REGISTRY.register("waterskin", WaterskinItem::new);
		POT_HANGER = block(RifttalesThirstModBlocks.POT_HANGER, new Item.Properties().stacksTo(1));
		POT = block(RifttalesThirstModBlocks.POT, new Item.Properties().stacksTo(1));
		BOWL_BLOCK = block(RifttalesThirstModBlocks.BOWL_BLOCK);
	}
	// Start of user code block custom items
	public static final RegistryObject<Item> FILTER = REGISTRY.register("filter", () -> new thirst.mcreator.rifttalesthirst.block.display.FilterDisplayItem(RifttalesThirstModBlocks.FILTER.get(), new Item.Properties()));

	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}