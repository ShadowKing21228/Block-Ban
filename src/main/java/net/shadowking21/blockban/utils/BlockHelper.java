package net.shadowking21.blockban.utils;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public class BlockHelper {

    @Nullable
    public static Block getBlockFromId(String id) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(id));
    }
}