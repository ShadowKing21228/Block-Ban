package net.shadowking21.blockban.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraftforge.registries.ForgeRegistries;
import net.shadowking21.blockban.config.JsonConfigProvider;
import net.shadowking21.blockban.utils.BlockHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelChunkSection.class)
public class LevelChunkSectionMixin {

    @Unique
    private int oreBan$y = 0;

    @Inject(method = "setBlockState(IIILnet/minecraft/world/level/block/state/BlockState;Z)Lnet/minecraft/world/level/block/state/BlockState;", at = @At("HEAD"))
    public void inject(int p_62992_, int y, int p_62994_, BlockState p_62995_, boolean p_62996_, CallbackInfoReturnable<BlockState> cir)
    {
        this.oreBan$y = y;
    }

    @ModifyVariable(method = "setBlockState(IIILnet/minecraft/world/level/block/state/BlockState;Z)Lnet/minecraft/world/level/block/state/BlockState;", at = @At(value = "HEAD"), index = 4, argsOnly = true)
    private BlockState injected(BlockState blockState) {
        return getReplacementIfBlacklisted(blockState, oreBan$y) != null ? getReplacementIfBlacklisted(blockState, oreBan$y) : blockState;
    }


    @Unique
    private BlockState getReplacementIfBlacklisted(BlockState original, int y) {
        var configMap = JsonConfigProvider.configData.blackList();
        var blockName = ForgeRegistries.BLOCKS.getKey(original.getBlock()).toString();

        if (JsonConfigProvider.configData.blackList().containsKey(blockName))
        {
            var blockState = BlockHelper.getBlockFromId(configMap.get(blockName));
            return blockState != null
                    ? blockState.defaultBlockState()
                    : (y > 0 ? Blocks.COBBLESTONE.defaultBlockState() : Blocks.DEEPSLATE.defaultBlockState());
        }
        return null;
    }
}