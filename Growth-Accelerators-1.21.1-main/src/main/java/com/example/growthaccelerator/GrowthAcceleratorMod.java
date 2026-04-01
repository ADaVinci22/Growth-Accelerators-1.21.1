package com.example.growthaccelerator;

import com.example.growthaccelerator.registry.ModBlocks;
import com.example.growthaccelerator.block.entity.ModBlockEntities;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(GrowthAcceleratorMod.MODID)
public class GrowthAcceleratorMod {
    public static final String MODID = "growthaccelerator";

    public GrowthAcceleratorMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(bus);
        ModBlocks.ITEMS.register(bus);
        ModBlockEntities.BLOCK_ENTITIES.register(bus);
    }
}
