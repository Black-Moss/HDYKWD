package com.blackmoss.hdykwd.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DisplayInfo.class)
public class DisplayInfoMixin {
    @ModifyVariable(
            method = "<init>",
            at = @At("HEAD"),
            argsOnly = true,
            remap = false,
            name = "hidden")
    private static boolean hdykwd$forceHidden(boolean hidden) {
        return true;
    }
}
