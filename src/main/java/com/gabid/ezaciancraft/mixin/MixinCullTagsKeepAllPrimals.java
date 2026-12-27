package com.gabid.ezaciancraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;

/// @apiNote Thaumcraft's [ThaumcraftApiHelper#cullTags] hard-caps generated aspect lists at 6 aspects and gives
/// primal aspects a lower weight (0.9) so they are culled first. With EzacianCraft's extra primal aspect
/// (primordium) that drops one of the seven primal aspects. Raise the cap to the primal count and stop
/// deprioritizing primals when the extra primal is present, so compound aspects get culled before primals.
/// With primordium disabled this leaves vanilla behaviour untouched.
@Mixin(value = ThaumcraftApiHelper.class, remap = false)
public class MixinCullTagsKeepAllPrimals {

    @ModifyConstant(method = "cullTags", constant = @Constant(intValue = 6))
    private static int primalAwareAspectLimit(int original) {
        return Math.max(
            original,
            Aspect.getPrimalAspects()
                .size());
    }

    @ModifyConstant(method = "cullTags", constant = @Constant(floatValue = 0.9F))
    private static float primalCullWeight(float original) {
        return Aspect.getPrimalAspects()
            .size() > 6 ? 1.1F : original;
    }
}
