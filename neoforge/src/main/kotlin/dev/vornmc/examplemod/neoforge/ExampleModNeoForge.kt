package dev.vornmc.examplemod.neoforge

import dev.vornmc.examplemod.ExampleCore
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import org.slf4j.LoggerFactory

@Mod(ExampleCore.MOD_ID)
class ExampleModNeoForge(eventBus: IEventBus, modContainer: ModContainer) {
    init {
        LoggerFactory.getLogger(ExampleCore.MOD_ID).info("Example Mod (NeoForge) initialised")
    }
}
