package dev.vornmc.skylore

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SkyloreCoreTest {
    @Test
    fun modIdIsStable() {
        assertEquals("skylore", SkyloreCore.MOD_ID)
    }

    @Test
    fun greetingUsesModId() {
        assertEquals("Hello from skylore", SkyloreCore.greeting())
    }
}
