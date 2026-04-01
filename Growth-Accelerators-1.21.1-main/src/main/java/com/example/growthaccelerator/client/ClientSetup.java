package com.example.growthaccelerator.client;

import com.example.growthaccelerator.block.entity.ModBlockEntities;
import com.example.growthaccelerator.client.renderer.GrowthAcceleratorRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.bus.api.SubscribeEvent;
import com.simibubi.create.foundation.blockEntity.renderer.BlockEntityRenderers;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        BlockEntityRenderers.register(
                ModBlockEntities.GROWTH_ACCELERATOR.get(),
                GrowthAcceleratorRenderer::new
        );
    }
}
