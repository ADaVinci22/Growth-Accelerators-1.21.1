package com.example.growthaccelerator.registry;

import com.example.growthaccelerator.GrowthAcceleratorMod;
import com.example.growthaccelerator.block.GrowthAcceleratorBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryObject;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Registries.BLOCK, GrowthAcceleratorMod.MODID);

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, GrowthAcceleratorMod.MODID);

    public static final RegistryObject<Block> GROWTH_ACCELERATOR =
            BLOCKS.register("growth_accelerator",
                    () -> new GrowthAcceleratorBlock(Block.Properties.of().strength(2.0f)));

    public static final RegistryObject<Item> GROWTH_ACCELERATOR_ITEM =
            ITEMS.register("growth_accelerator",
                    () -> new BlockItem(GROWTH_ACCELERATOR.get(), new Item.Properties()));
}
