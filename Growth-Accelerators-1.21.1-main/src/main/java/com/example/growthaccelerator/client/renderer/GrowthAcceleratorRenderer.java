package com.example.growthaccelerator.client.renderer;

import com.example.growthaccelerator.block.entity.GrowthAcceleratorBlockEntity;
import com.example.growthaccelerator.client.ModPartials;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.foundation.render.SuperByteBuffer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.Direction;

public class GrowthAcceleratorRenderer extends KineticBlockEntityRenderer<GrowthAcceleratorBlockEntity> {

    public GrowthAcceleratorRenderer(Context context) {
        super(context);
    }

    @Override
    protected void renderSafe(GrowthAcceleratorBlockEntity be, float partialTicks,
                              PoseStack ms, MultiBufferSource buffer, int light, int overlay) {

        float speed = be.getSpeed();

        for (Direction dir : Direction.values()) {

            if (!be.getBlockState().getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.AXIS)
                    .equals(dir.getAxis()))
                continue;

            SuperByteBuffer shaft = getRotatedModel(be, ModPartials.SHAFT, dir, speed);

            shaft.light(light)
                 .renderInto(ms, buffer.getBuffer(shaft.renderType()));
        }
    }
}
