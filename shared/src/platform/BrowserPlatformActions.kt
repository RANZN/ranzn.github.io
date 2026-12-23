package com.ranjan.myportfolio.platform

import com.ranjan.myportfolio.domain.platform.PlatformActions
import kotlinx.browser.document
import kotlinx.browser.window
import org.w3c.dom.HTMLAnchorElement

class BrowserPlatformActions : PlatformActions {

    override fun openExternalUrl(url: String) {
        if (url.isBlank()) return
        if (url.startsWith("mailto:") || url.startsWith("tel:")) {
            window.location.href = url
        } else {
            window.open(url, "_blank")
        }
    }

    override fun downloadFile(url: String, fileName: String) {
        if (url.isBlank()) return
        val anchor = document.createElement("a") as HTMLAnchorElement
        anchor.href = url
        anchor.download = fileName
        anchor.target = "_blank"
        anchor.rel = "noopener"
        document.body?.appendChild(anchor)
        anchor.click()
        document.body?.removeChild(anchor)
    }
    
    override fun setDocumentTitle(title: String) {
        if (title.isNotBlank()) {
            document.title = title
        }
    }
}
