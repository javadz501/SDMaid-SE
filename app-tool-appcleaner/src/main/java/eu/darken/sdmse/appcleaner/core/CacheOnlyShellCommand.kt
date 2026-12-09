package eu.darken.sdmse.appcleaner.core

/**
 * Builds the PackageManager shell command that invokes the same cache-deletion API used by
 * Android Settings. The option is used only when the device advertises it in "pm help".
 */
internal object CacheOnlyShellCommand {

    private val packageNamePattern = Regex("[A-Za-z0-9_]+(?:\\.[A-Za-z0-9_]+)+")

    fun isSupported(helpOutput: String): Boolean {
        val normalized = helpOutput.replace(Regex("\\s+"), " ")
        return normalized.contains("clear [--user USER_ID] [--cache-only] PACKAGE")
    }

    fun buildCommand(userId: Int, packageName: String): String? {
        if (userId < 0 || !packageNamePattern.matches(packageName)) return null
        return "pm clear --user $userId --cache-only $packageName"
    }

    fun isSuccessful(exitCode: Int, output: Collection<String>): Boolean {
        return exitCode == 0 && output.any { it.trim() == "Success" }
    }
}
