package thirst.mcreator.rifttalesthirst.block.renderer;

import thirst.mcreator.rifttalesthirst.block.model.FilterDisplayModel;
import thirst.mcreator.rifttalesthirst.block.display.FilterDisplayItem;

import software.bernie.geckolib.renderer.GeoItemRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

public class FilterDisplayItemRenderer extends GeoItemRenderer<FilterDisplayItem> {
	public FilterDisplayItemRenderer() {
		super(new FilterDisplayModel());
	}

	@Override
	public RenderType getRenderType(FilterDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}