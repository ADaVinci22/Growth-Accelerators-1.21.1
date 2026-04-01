package com.example.growthaccelerator.block;

import com.example.growthaccelerator.block.entity.GrowthAcceleratorBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Direction.Axis;

public class GrowthAcceleratorBlock extends RotatedPillarKineticBlock {

    public GrowthAcceleratorBlock(Properties properties) {
        super(properties);
    }

    // 🧠 Auto-align OR fallback to player look
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        // Try to align with adjacent shafts
        for (Direction dir : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(dir));

            if (neighbor.getBlock() instanceof IRotate rotate) {
                if (rotate.hasShaftTowards(level, pos.relative(dir), neighbor, dir.getOpposite())) {
                    return this.defaultBlockState().setValue(AXIS, dir.getAxis());
                }
            }
        }

        // Fallback → player look direction
        return this.defaultBlockState()
                .setValue(AXIS, context.getNearestLookingDirection().getAxis());
    }

    // ⚙️ Shaft connections based on axis
    @Override
    public boolean hasShaftTowards(LevelReader level, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AXIS);
    }

    // 🔄 Wrench rotation (Create handles this automatically for RotatedPillarKineticBlock)
    @Override
    public BlockState rotate(BlockState state, net.minecraft.world.level.block.Rotation rotation) {
        return super.rotate(state, rotation);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GrowthAcceleratorBlockEntity(pos, state);
    }
}
