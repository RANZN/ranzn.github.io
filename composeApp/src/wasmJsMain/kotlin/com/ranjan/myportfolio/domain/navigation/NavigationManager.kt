package com.ranjan.myportfolio.domain.navigation

import com.ranjan.myportfolio.domain.models.NavigationSection

interface NavigationManager {
    fun getCurrentSection(): NavigationSection
    fun updateUrl(section: NavigationSection)
    fun setupNavigationListener(onNavigationChange: (NavigationSection) -> Unit)
    fun removeNavigationListener()
}
