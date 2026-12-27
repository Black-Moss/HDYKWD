package com.blackmoss.hdykwd;

import net.minecraftforge.fml.common.Mod;
import org.spongepowered.asm.mixin.Mixins;

@Mod(modid = HDYKWD.MODID, name = HDYKWD.NAME, version = HDYKWD.VERSION)
public class HDYKWD {
    public static final String MODID = "hdykwd";
    public static final String NAME = "How do you know what I done";
    public static final String VERSION = "5.0.0";

    public HDYKWD() {
        Mixins.addConfiguration("mixins.hdykwd.json");
    }
}
