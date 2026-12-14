package dev.vornmc.examplemod.forge

import dev.vornmc.examplemod.ExampleCore
import net.minecraftforge.fml.common.Mod
import org.slf4j.LoggerFactory

@Mod(ExampleCore.MOD_ID)
class ExampleModForge {
    init {
        LoggerFactory.getLogger(ExampleCore.MOD_ID).info("Example Mod (Forge) initialised")
    }
}
