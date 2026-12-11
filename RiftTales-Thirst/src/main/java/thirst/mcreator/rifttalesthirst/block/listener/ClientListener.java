package thirst.mcreator.rifttalesthirst.block.listener;

import thirst.mcreator.rifttalesthirst.init.RifttalesThirstModBlockEntities;
import thirst.mcreator.rifttalesthirst.block.renderer.FilterTileRenderer;
import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(modid = RifttalesThirstMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientListener {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(RifttalesThirstModBlockEntities.FILTER.get(), context -> new FilterTileRenderer());
	}
}