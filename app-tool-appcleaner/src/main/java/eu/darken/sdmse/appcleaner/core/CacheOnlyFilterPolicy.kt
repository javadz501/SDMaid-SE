package eu.darken.sdmse.appcleaner.core

import eu.darken.sdmse.appcleaner.core.forensics.ExpendablesFilter
import eu.darken.sdmse.appcleaner.core.forensics.filter.CodeCacheFilter
import eu.darken.sdmse.appcleaner.core.forensics.filter.DefaultCachesPrivateFilter
import eu.darken.sdmse.appcleaner.core.forensics.filter.DefaultCachesPublicFilter
import eu.darken.sdmse.appcleaner.core.forensics.filter.WebViewCacheFilter

/**
 * Restricts AppCleaner to cache-only targets. Keep this allowlist as the single
 * policy source for both scanning and deletion.
 */
internal object CacheOnlyFilterPolicy {
    fun filter(
        factories: Set<@JvmSuppressWildcards ExpendablesFilter.Factory>,
    ): Set<ExpendablesFilter.Factory> = factories.filterTo(linkedSetOf()) { factory ->
        factory is DefaultCachesPrivateFilter.Factory ||
            factory is DefaultCachesPublicFilter.Factory ||
            factory is CodeCacheFilter.Factory ||
            factory is WebViewCacheFilter.Factory
    }
}
