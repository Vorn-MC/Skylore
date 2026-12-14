package dev.vornmc.skylore.neoforge

import dev.vornmc.skylore.SkyloreCore
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import org.slf4j.LoggerFactory

@Mod(SkyloreCore.MOD_ID)
class SkyloreNeoForge(eventBus: IEventBus, modContainer: ModContainer) {
    init {
        LoggerFactory.getLogger(SkyloreCore.MOD_ID).info("Skylore (NeoForge) initialised")
    }
}
