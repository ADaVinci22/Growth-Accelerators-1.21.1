package com.example.growthaccelerator.block.entity;

import com.example.growthaccelerator.GrowthAcceleratorMod;
import com.example.growthaccelerator.registry.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryObject;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, GrowthAcceleratorMod.MODID);

    public static final RegistryObject<BlockEntityType<GrowthAcceleratorBlockEntity>> GROWTH_ACCELERATOR =
            BLOCK_ENTITIES.register("growth_accelerator",
                    () -> BlockEntityType.Builder.of(
                            GrowthAcceleratorBlockEntity::new,
                            ModBlocks.GROWTH_ACCELERATOR.get()
                    ).build(null));
}
