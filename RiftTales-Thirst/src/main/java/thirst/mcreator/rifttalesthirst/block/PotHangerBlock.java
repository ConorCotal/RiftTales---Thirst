package thirst.mcreator.rifttalesthirst.block;

import thirst.mcreator.rifttalesthirst.procedures.PotHangerOnBlockRightclickedProcedure;
import thirst.mcreator.rifttalesthirst.procedures.PotHangerBlockIsPlacedByProcedure;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import com.google.common.collect.ImmutableMap;

public class PotHangerBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final IntegerProperty HANGING_POT_STATE = IntegerProperty.create("hanging_pot_state", 0, 4);
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public PotHangerBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(HANGING_POT_STATE, 0));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(-6, 13, 6, 22, 16, 9), box(-4, -16, -2, -1, 18, 2), box(-5, -16, 14, -2, 18, 18), box(17, -16, -2, 20, 18, 2), box(18, -16, 14, 21, 18, 18), box(-5.25, 3, 5, -0.75, 9, 11), box(16.75, 3, 5, 21.25, 9, 11));
				case EAST -> Shapes.or(box(7, 13, -6, 10, 16, 22), box(14, -16, -4, 18, 18, -1), box(-2, -16, -5, 2, 18, -2), box(14, -16, 17, 18, 18, 20), box(-2, -16, 18, 2, 18, 21), box(5, 3, -5.25, 11, 9, -0.75), box(5, 3, 16.75, 11, 9, 21.25));
				case WEST -> Shapes.or(box(6, 13, -6, 9, 16, 22), box(-2, -16, 17, 2, 18, 20), box(14, -16, 18, 18, 18, 21), box(-2, -16, -4, 2, 18, -1), box(14, -16, -5, 18, 18, -2), box(5, 3, 16.75, 11, 9, 21.25), box(5, 3, -5.25, 11, 9, -0.75));
				default -> Shapes.or(box(-6, 13, 7, 22, 16, 10), box(17, -16, 14, 20, 18, 18), box(18, -16, -2, 21, 18, 2), box(-4, -16, 14, -1, 18, 18), box(-5, -16, -2, -2, 18, 2), box(16.75, 3, 5, 21.25, 9, 11), box(-5.25, 3, 5, -0.75, 9, 11));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING, HANGING_POT_STATE);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(HANGING_POT_STATE, 0);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public void setPlacedBy(Level world, BlockPos pos, BlockState blockstate, LivingEntity entity, ItemStack itemstack) {
		super.setPlacedBy(world, pos, blockstate, entity, itemstack);
		PotHangerBlockIsPlacedByProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
	}

	@Override
	public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
		super.use(blockstate, world, pos, entity, hand, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		PotHangerOnBlockRightclickedProcedure.execute(world, x, y, z, blockstate, entity);
		return InteractionResult.SUCCESS;
	}
}