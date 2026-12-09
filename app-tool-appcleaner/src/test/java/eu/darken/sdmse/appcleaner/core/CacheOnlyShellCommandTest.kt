package eu.darken.sdmse.appcleaner.core

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class CacheOnlyShellCommandTest {

    @Test
    fun supportsOnlyExplicitlyAdvertisedCacheOnlySyntax() {
        CacheOnlyShellCommand.isSupported(
            "Package manager commands:\n  clear [--user USER_ID] [--cache-only] PACKAGE\n"
        ) shouldBe true

        CacheOnlyShellCommand.isSupported(
            "clear [--user USER_ID] PACKAGE\nDeletes all data associated with a package."
        ) shouldBe false

        CacheOnlyShellCommand.isSupported(
            "other-command [--cache-only] PACKAGE"
        ) shouldBe false
    }

    @Test
    fun buildsUserScopedCacheOnlyCommand() {
        CacheOnlyShellCommand.buildCommand(0, "com.example.app") shouldBe
            "pm clear --user 0 --cache-only com.example.app"
    }

    @Test
    fun rejectsInvalidCommandArguments() {
        CacheOnlyShellCommand.buildCommand(-1, "com.example.app") shouldBe null
        CacheOnlyShellCommand.buildCommand(0, "com.example.app;pm clear") shouldBe null
    }

    @Test
    fun requiresSuccessExitCodeAndMarker() {
        CacheOnlyShellCommand.isSuccessful(0, listOf("Success")) shouldBe true
        CacheOnlyShellCommand.isSuccessful(1, listOf("Success")) shouldBe false
        CacheOnlyShellCommand.isSuccessful(0, listOf("Failed")) shouldBe false
    }
}
