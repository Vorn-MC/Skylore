package dev.vornmc.examplemod

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ExampleCoreTest {
    @Test
    fun modIdIsStable() {
        assertEquals("examplemod", ExampleCore.MOD_ID)
    }

    @Test
    fun greetingUsesModId() {
        assertEquals("Hello from examplemod", ExampleCore.greeting())
    }
}
