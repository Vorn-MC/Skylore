package dev.vornmc.examplemod.fabric

import dev.vornmc.examplemod.ExampleCore
import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object ExampleModFabric : ModInitializer {
    private val logger = LoggerFactory.getLogger(ExampleCore.MOD_ID)

    override fun onInitialize() {
        logger.info("Example Mod (Fabric) initialised")
    }
}
