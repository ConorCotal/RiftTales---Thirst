package thirst.mcreator.rifttalesthirst.client.screens;

import thirst.mcreator.rifttalesthirst.procedures.ThirstBarOverlayControllerProcedure;
import thirst.mcreator.rifttalesthirst.procedures.ThirstBarDisplayOverlayIngameProcedure;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

@Mod.EventBusSubscriber(Dist.CLIENT)
public class ThirstBarOverlay {
	private static final ResourceLocation SPRITE_0 = new ResourceLocation("rifttales_thirst:textures/screens/thirst_bar.png");

	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getWindow().getGuiScaledWidth();
		int h = event.getWindow().getGuiScaledHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (ThirstBarDisplayOverlayIngameProcedure.execute(entity)) {

			event.getGuiGraphics().blit(SPRITE_0, w / 2 + 9, h - 49, 0, Mth.clamp((int) ThirstBarOverlayControllerProcedure.execute(entity) * 9, 0, 180), 82, 9, 82, 189);

		}
	}
}