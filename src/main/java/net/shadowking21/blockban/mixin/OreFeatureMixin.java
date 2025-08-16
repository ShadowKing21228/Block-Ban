package net.shadowking21.blockban.mixin;

//@Mixin(OreFeature.class)
public class OreFeatureMixin {
//
//    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
//    private void onPlace(FeaturePlaceContext<OreConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
//        OreConfiguration config = context.config();
//        List<OreConfiguration.TargetBlockState> originalTargets = config.targetStates;
//        List<OreConfiguration.TargetBlockState> newTargets = new ArrayList<>(originalTargets.size());
//
//        for (OreConfiguration.TargetBlockState target : originalTargets) {
//            BlockState original = target.state;
//            BlockState replacement = getReplacementIfBlacklisted(original, context.origin().getY());
//
//            if (replacement != null) {
//                newTargets.add(OreConfiguration.target(target.target, replacement));
//            } else {
//                newTargets.add(target);
//            }
//        }
//
//        ((TargetBlockStateAccessor) config).setTargetStates(newTargets);
//    }
//
//    private BlockState getReplacementIfBlacklisted(BlockState original, int y) {
//        for (String oreId : Config.oreBlackList.get()) {
//            Block block = BlockHelper.getBlockFromId(oreId);
//            if (block != null && original.is(block)) {
//                Block fallback = BlockHelper.getBlockFromId(Config.defaultMoreThenZeroBlock.get());
//                return fallback != null
//                        ? fallback.defaultBlockState()
//                        : (y > 0 ? Blocks.COBBLESTONE.defaultBlockState() : Blocks.DEEPSLATE.defaultBlockState());
//            }
//        }
//        return null;
//    }
}