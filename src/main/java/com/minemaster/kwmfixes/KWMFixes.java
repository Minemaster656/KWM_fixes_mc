package com.minemaster.kwmfixes;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(KWMFixes.MOD_ID)
public final class KWMFixes {
    public static final String MOD_ID = "kwmfixes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public KWMFixes() {
        LOGGER.info("KWM Fixes initialized");
    }
}
