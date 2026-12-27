package com.blackmoss.hdykwd.mixin;

import net.minecraft.advancements.DisplayInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DisplayInfo.class)
public class DisplayInfoMixin {
    @ModifyVariable(
            method = "<init>",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 2
    )
    private static boolean hdykwd$forceHidden(boolean bl3) {
        return true;
    }
}
