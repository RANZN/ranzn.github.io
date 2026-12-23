package com.ranjan.myportfolio.navigation

import com.ranjan.myportfolio.domain.models.NavigationSection
import com.ranjan.myportfolio.domain.navigation.NavigationManager
import kotlinx.browser.window
import org.w3c.dom.events.Event

/**
 * Browser-specific implementation of NavigationManager
 * Handles URL hash-based navigation for web platform
 */
class BrowserNavigationManager : NavigationManager {

    private var navigationListener: ((NavigationSection) -> Unit)? = null
    private val popStateHandler: (Event) -> Unit = {
        navigationListener?.invoke(getCurrentSection())
    }

    override fun getCurrentSection(): NavigationSection {
        val hash = window.location.hash
        return if (hash.startsWith("#")) {
            NavigationSection.fromUrlHash(hash.substring(1))
        } else {
            NavigationSection.ABOUT
        }
    }

    @OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
    override fun updateUrl(section: NavigationSection) {
        val newUrl = "${window.location.pathname}#${section.slug}"
        window.history.pushState(null, "", newUrl)
    }

    override fun setupNavigationListener(onNavigationChange: (NavigationSection) -> Unit) {
        navigationListener = onNavigationChange
        window.addEventListener("popstate", popStateHandler)
    }

    override fun removeNavigationListener() {
        window.removeEventListener("popstate", popStateHandler)
        navigationListener = null
    }
}
