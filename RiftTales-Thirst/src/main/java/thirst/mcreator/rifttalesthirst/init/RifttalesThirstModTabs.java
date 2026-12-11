/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package thirst.mcreator.rifttalesthirst.init;

import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

public class RifttalesThirstModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RifttalesThirstMod.MODID);
	public static final RegistryObject<CreativeModeTab> THIRST_TAB = REGISTRY.register("thirst_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.rifttales_thirst.thirst_tab")).icon(() -> new ItemStack(RifttalesThirstModItems.WATERSKIN.get())).displayItems((parameters, tabData) -> {
				tabData.accept(RifttalesThirstModItems.WATERSKIN.get());
				tabData.accept(RifttalesThirstModBlocks.POT_HANGER.get().asItem());
				tabData.accept(RifttalesThirstModBlocks.POT.get().asItem());
				tabData.accept(RifttalesThirstModBlocks.FILTER.get().asItem());
				tabData.accept(RifttalesThirstModBlocks.BOWL_BLOCK.get().asItem());
			}).build());
}