package thirst.mcreator.rifttalesthirst.block.model;

import thirst.mcreator.rifttalesthirst.block.entity.FilterTileEntity;
import thirst.mcreator.rifttalesthirst.block.FilterBlock;

import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.cache.GeckoLibCache;

import net.minecraft.resources.ResourceLocation;

public class FilterBlockModel extends GeoModel<FilterTileEntity> {
	private static final ResourceLocation MODEL_BLOCK = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_stand.geo.json");
	private static final ResourceLocation ANIM_BLOCK = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_stand.animation.json");
	private static final ResourceLocation MODEL_ENTITY = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_stand.geo.json");
	private static final ResourceLocation ANIM_ENTITY = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_stand.animation.json");
	private static final ResourceLocation MODEL_FLAT = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_stand.geo.json");
	private static final ResourceLocation ANIM_FLAT = ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_stand.animation.json");

	private static ResourceLocation resolveModel(ResourceLocation block, ResourceLocation entity, ResourceLocation flat) {
		if (GeckoLibCache.getBakedModels().containsKey(block))
			return block;
		if (GeckoLibCache.getBakedModels().containsKey(entity))
			return entity;
		return flat;
	}

	private static ResourceLocation resolveAnim(ResourceLocation block, ResourceLocation entity, ResourceLocation flat) {
		if (GeckoLibCache.getBakedAnimations().containsKey(block))
			return block;
		if (GeckoLibCache.getBakedAnimations().containsKey(entity))
			return entity;
		return flat;
	}

	public static boolean hasAnimations() {
		if (GeckoLibCache.getBakedAnimations().containsKey(ANIM_BLOCK) || GeckoLibCache.getBakedAnimations().containsKey(ANIM_ENTITY) || GeckoLibCache.getBakedAnimations().containsKey(ANIM_FLAT))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_no_rope.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_no_rope.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_no_rope.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_3.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_3.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_3.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_2.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_2.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_2.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_1.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_1.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_1.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_0.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_0.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_0.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_coal.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_coal.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_coal.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_sand.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_sand.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_sand.animation.json")))
			return true;
		if (GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_gravel.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_gravel.animation.json"))
				|| GeckoLibCache.getBakedAnimations().containsKey(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_gravel.animation.json")))
			return true;
		return false;
	}

	@Override
	public ResourceLocation getAnimationResource(FilterTileEntity animatable) {
		final int blockstate = animatable.getBlockState().getValue(FilterBlock.BLOCKSTATE);
		if (blockstate == 1)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_no_rope.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_no_rope.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_no_rope.animation.json"));
		if (blockstate == 2)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_3.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_3.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_3.animation.json"));
		if (blockstate == 3)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_2.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_2.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_2.animation.json"));
		if (blockstate == 4)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_1.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_1.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_1.animation.json"));
		if (blockstate == 5)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_0.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_0.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_0.animation.json"));
		if (blockstate == 6)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_coal.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_coal.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_coal.animation.json"));
		if (blockstate == 7)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_sand.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_sand.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_sand.animation.json"));
		if (blockstate == 8)
			return resolveAnim(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/block/filter_log_gravel.animation.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/entity/filter_log_gravel.animation.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "animations/filter_log_gravel.animation.json"));
		return resolveAnim(ANIM_BLOCK, ANIM_ENTITY, ANIM_FLAT);
	}

	@Override
	public ResourceLocation getModelResource(FilterTileEntity animatable) {
		final int blockstate = animatable.getBlockState().getValue(FilterBlock.BLOCKSTATE);
		if (blockstate == 1)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_no_rope.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_no_rope.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_no_rope.geo.json"));
		if (blockstate == 2)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_3.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_3.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_3.geo.json"));
		if (blockstate == 3)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_2.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_2.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_2.geo.json"));
		if (blockstate == 4)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_1.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_1.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_1.geo.json"));
		if (blockstate == 5)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_0.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_0.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_0.geo.json"));
		if (blockstate == 6)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_coal.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_coal.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_coal.geo.json"));
		if (blockstate == 7)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_sand.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_sand.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_sand.geo.json"));
		if (blockstate == 8)
			return resolveModel(ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/block/filter_log_gravel.geo.json"), ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/entity/filter_log_gravel.geo.json"),
					ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "geo/filter_log_gravel.geo.json"));
		return resolveModel(MODEL_BLOCK, MODEL_ENTITY, MODEL_FLAT);
	}

	@Override
	public ResourceLocation getTextureResource(FilterTileEntity animatable) {
		final int blockstate = animatable.getBlockState().getValue(FilterBlock.BLOCKSTATE);
		if (blockstate == 1)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 2)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 3)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 4)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 5)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 6)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 7)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		if (blockstate == 8)
			return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
		return ResourceLocation.fromNamespaceAndPath("rifttales_thirst", "textures/block/texture.png");
	}
}