package thirst.mcreator.rifttalesthirst.block.renderer;

import thirst.mcreator.rifttalesthirst.RifttalesThirstMod;
import thirst.mcreator.rifttalesthirst.block.FilterBlock;
import thirst.mcreator.rifttalesthirst.block.FilterWaterFlow;
import thirst.mcreator.rifttalesthirst.block.entity.FilterTileEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import org.joml.Matrix3f;
import org.joml.Matrix4f;

@Mod.EventBusSubscriber(modid = RifttalesThirstMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class FilterWaterFlowRenderer {
	private static final int SEARCH_RADIUS = 32;
	private static final ResourceLocation WATER_STILL = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_still");
	private static final ResourceLocation WATER_FLOW = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_flow");
	private static final RenderType RENDER_TYPE = RenderType.entityTranslucent(TextureAtlas.LOCATION_BLOCKS);

	private FilterWaterFlowRenderer() {
	}

	@SubscribeEvent
	public static void renderWater(RenderLevelStageEvent event) {
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES)
			return;
		Minecraft minecraft = Minecraft.getInstance();
		Level level = minecraft.level;
		if (level == null)
			return;

		var camera = event.getCamera().getPosition();
		int minChunkX = (Mth.floor(camera.x - SEARCH_RADIUS)) >> 4;
		int maxChunkX = (Mth.floor(camera.x + SEARCH_RADIUS)) >> 4;
		int minChunkZ = (Mth.floor(camera.z - SEARCH_RADIUS)) >> 4;
		int maxChunkZ = (Mth.floor(camera.z + SEARCH_RADIUS)) >> 4;
		PoseStack poseStack = event.getPoseStack();
		poseStack.pushPose();
		poseStack.translate(-camera.x, -camera.y, -camera.z);
		var bufferSource = minecraft.renderBuffers().bufferSource();
		VertexConsumer vertices = bufferSource.getBuffer(RENDER_TYPE);
		var atlas = minecraft.getTextureAtlas(TextureAtlas.LOCATION_BLOCKS);
		TextureAtlasSprite stillWater = atlas.apply(WATER_STILL);
		TextureAtlasSprite flowingWater = atlas.apply(WATER_FLOW);

		for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
			for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
				var loadedChunk = level.getChunkSource().getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
				if (!(loadedChunk instanceof LevelChunk chunk))
					continue;
				for (var blockEntity : chunk.getBlockEntities().values()) {
					if (!(blockEntity instanceof FilterTileEntity filter))
						continue;
					BlockPos pos = filter.getBlockPos();
					if (pos.distToCenterSqr(camera) > SEARCH_RADIUS * SEARCH_RADIUS)
						continue;
					float progress = FilterWaterFlow.getPourProgress(level, pos);
					drawWater(vertices, poseStack.last(), stillWater, flowingWater, filter.getBlockState().getValue(FilterBlock.FACING), pos, progress,
							FilterWaterFlow.isPouring(level, pos), FilterWaterFlow.isFunnelStreamActive(level, pos), level, pos);
				}
			}
		}

		poseStack.popPose();
		bufferSource.endBatch(RENDER_TYPE);
	}

	private static void drawWater(VertexConsumer vertices, PoseStack.Pose pose, TextureAtlasSprite stillWater, TextureAtlasSprite flowingWater, Direction facing, BlockPos pos, float progress,
			boolean topActive, boolean streamActive, Level level, BlockPos blockPos) {
		float halfSize = (float) (0.025 + 0.255 * Math.sqrt(1.0F - progress));
		double centerX = pos.getX() + 0.5;
		double centerZ = pos.getZ() + 0.5;
		double surfaceY = pos.getY() + 21.8 / 16.0;
		float u0 = stillWater.getU0();
		float u1 = stillWater.getU1();
		float v0 = stillWater.getV0();
		float v1 = stillWater.getV1();

		if (topActive) {
			vertex(vertices, pose, centerX - halfSize, surfaceY, centerZ - halfSize, u0, v0, 0, 1, 0);
			vertex(vertices, pose, centerX - halfSize, surfaceY, centerZ + halfSize, u0, v1, 0, 1, 0);
			vertex(vertices, pose, centerX + halfSize, surfaceY, centerZ + halfSize, u1, v1, 0, 1, 0);
			vertex(vertices, pose, centerX + halfSize, surfaceY, centerZ - halfSize, u1, v0, 0, 1, 0);
		}

		if (streamActive)
			drawFunnelStream(vertices, pose, flowingWater, facing, pos, centerX, centerZ, FilterWaterFlow.getFunnelStreamProgress(level, blockPos));
	}

	private static void drawFunnelStream(VertexConsumer vertices, PoseStack.Pose pose, TextureAtlasSprite sprite, Direction facing, BlockPos pos, double centerX, double centerZ, float streamProgress) {
		double streamX = centerX + facing.getStepX() * 0.72;
		double streamZ = centerZ + facing.getStepZ() * 0.72;
		double bottomY = pos.getY() - 0.55;
		double topY = pos.getY() + 0.32;
		double width = 0.018;
		float u0 = sprite.getU0();
		float u1 = sprite.getU1();
		float v0 = sprite.getV0();
		float v1 = sprite.getV1();
		double westX = streamX - width;
		double eastX = streamX + width;
		double northZ = streamZ - width;
		double southZ = streamZ + width;

		drawStreamFace(vertices, pose, westX, northZ, westX, northZ, eastX, northZ, eastX, northZ, bottomY, topY, u0, u1, v0, v1, 0, 0, -1);
		drawStreamFace(vertices, pose, eastX, northZ, eastX, northZ, eastX, southZ, eastX, southZ, bottomY, topY, u0, u1, v0, v1, 1, 0, 0);
		drawStreamFace(vertices, pose, eastX, southZ, eastX, southZ, westX, southZ, westX, southZ, bottomY, topY, u0, u1, v0, v1, 0, 0, 1);
		drawStreamFace(vertices, pose, westX, southZ, westX, southZ, westX, northZ, westX, northZ, bottomY, topY, u0, u1, v0, v1, -1, 0, 0);
	}

	private static void drawStreamFace(VertexConsumer vertices, PoseStack.Pose pose, double x1, double z1, double x2, double z2, double x3, double z3, double x4, double z4,
			double bottomY, double topY, float u0, float u1, float v0, float v1, float normalX, float normalY, float normalZ) {
		vertex(vertices, pose, x1, bottomY, z1, u0, v1, normalX, normalY, normalZ);
		vertex(vertices, pose, x2, topY, z2, u0, v0, normalX, normalY, normalZ);
		vertex(vertices, pose, x3, topY, z3, u1, v0, normalX, normalY, normalZ);
		vertex(vertices, pose, x4, bottomY, z4, u1, v1, normalX, normalY, normalZ);
	}

	private static void vertex(VertexConsumer vertices, PoseStack.Pose pose, double x, double y, double z, float u, float v, float normalX, float normalY, float normalZ) {
		Matrix4f poseMatrix = pose.pose();
		Matrix3f normalMatrix = pose.normal();
		vertices.vertex(poseMatrix, (float) x, (float) y, (float) z)
				.color(105, 175, 255, 190)
				.uv(u, v)
				.overlayCoords(OverlayTexture.NO_OVERLAY)
				.uv2(LightTexture.FULL_BRIGHT)
				.normal(normalMatrix, normalX, normalY, normalZ)
				.endVertex();
	}
}
