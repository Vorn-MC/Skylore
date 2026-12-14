package dev.vornmc.skylore.forge

import dev.vornmc.skylore.SkyloreCore
import net.minecraftforge.fml.common.Mod
import org.slf4j.LoggerFactory

@Mod(SkyloreCore.MOD_ID)
class SkyloreForge {
    init {
        LoggerFactory.getLogger(SkyloreCore.MOD_ID).info("Skylore (Forge) initialised")
    }
}
