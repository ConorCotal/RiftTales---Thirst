package thirst.mcreator.rifttalesthirst.block.model;

import thirst.mcreator.rifttalesthirst.block.display.FilterDisplayItem;

import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.cache.GeckoLibCache;

import net.minecraft.resources.ResourceLocation;

public class FilterDisplayModel extends GeoModel<FilterDisplayItem> {
	private static final ResourceLocation MODEL_BLOCK = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_stand.geo.json");
	private static final ResourceLocation ANIM_BLOCK = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_stand.animation.json");
	private static final ResourceLocation MODEL_ENTITY = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_stand.geo.json");
	private static final ResourceLocation ANIM_ENTITY = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_stand.animation.json");
	private static final ResourceLocation MODEL_FLAT = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_stand.geo.json");
	private static final ResourceLocation ANIM_FLAT = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_stand.animation.json");
	private static final ResourceLocation MODEL_ITEM = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/item/filter_stand.geo.json");
	private static final ResourceLocation ANIM_ITEM = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/item/filter_stand.animation.json");

	@Override
	public ResourceLocation getModelResource(FilterDisplayItem animatable) {
		if (GeckoLibCache.getBakedModels().containsKey(MODEL_BLOCK))
			return MODEL_BLOCK;
		if (GeckoLibCache.getBakedModels().containsKey(MODEL_ENTITY))
			return MODEL_ENTITY;
		if (GeckoLibCache.getBakedModels().containsKey(MODEL_FLAT))
			return MODEL_FLAT;
		return MODEL_ITEM;
	}

	@Override
	public ResourceLocation getAnimationResource(FilterDisplayItem animatable) {
		if (GeckoLibCache.getBakedAnimations().containsKey(ANIM_BLOCK))
			return ANIM_BLOCK;
		if (GeckoLibCache.getBakedAnimations().containsKey(ANIM_ENTITY))
			return ANIM_ENTITY;
		if (GeckoLibCache.getBakedAnimations().containsKey(ANIM_FLAT))
			return ANIM_FLAT;
		return ANIM_ITEM;
	}

	@Override
	public ResourceLocation getTextureResource(FilterDisplayItem entity) {
		return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
	}
}