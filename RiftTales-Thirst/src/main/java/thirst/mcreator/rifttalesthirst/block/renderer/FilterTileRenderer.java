package thirst.mcreator.rifttalesthirst.block.renderer;

import thirst.mcreator.rifttalesthirst.block.model.FilterBlockModel;
import thirst.mcreator.rifttalesthirst.block.entity.FilterTileEntity;

import software.bernie.geckolib.renderer.GeoBlockRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

public class FilterTileRenderer extends GeoBlockRenderer<FilterTileEntity> {
	public FilterTileRenderer() {
		super(new FilterBlockModel());
	}

	@Override
	public RenderType getRenderType(FilterTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}