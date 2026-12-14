package dev.vornmc.skylore.fabric

import dev.vornmc.skylore.SkyloreCore
import net.fabricmc.api.ModInitializer
import org.slf4j.LoggerFactory

object SkyloreFabric : ModInitializer {
    private val logger = LoggerFactory.getLogger(SkyloreCore.MOD_ID)

    override fun onInitialize() {
        logger.info("Skylore (Fabric) initialised")
    }
}
