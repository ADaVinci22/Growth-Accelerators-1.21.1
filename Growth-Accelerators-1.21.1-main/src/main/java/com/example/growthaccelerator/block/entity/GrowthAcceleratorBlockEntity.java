package com.example.growthaccelerator.block.entity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public class GrowthAcceleratorBlockEntity extends KineticBlockEntity {

    public GrowthAcceleratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.GROWTH_ACCELERATOR.get(), pos, state);
    }

    @Override
    public void tick() {
        super.tick();

        if (level == null || level.isClientSide) return;

        float speed = Math.abs(getSpeed());
        if (speed < 1) return;

        int rate = (int) (Math.log1p(speed) * 2);
        if (rate <= 0) return;

        accelerateNeighbors((ServerLevel) level, worldPosition, rate);
    }

    private void accelerateNeighbors(ServerLevel level, BlockPos pos, int rate) {
        RandomSource random = level.random;

        for (Direction dir : Direction.values()) {
            BlockPos target = pos.relative(dir);
            BlockState state = level.getBlockState(target);

            if (state.isRandomlyTicking()) {
                for (int i = 0; i < rate; i++) {
                    state.randomTick(level, target, random);
                }
            }
        }
    }

    @Override
    public float calculateStressApplied() {
        return 4.0f;
    }
}
