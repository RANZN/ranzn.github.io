package com.ranjan.myportfolio

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.ranjan.myportfolio.di.appModule
import kotlinx.browser.document
import org.koin.core.context.startKoin

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    startKoin {
        modules(appModule)
    }

    document.getElementById("loading-splash")?.remove()
    val root = document.getElementById("compose-app") ?: document.body!!

    ComposeViewport(root) {
        App()
    }
}
