package com.ranjan.myportfolio.domain.platform

interface PlatformActions {
    fun openExternalUrl(url: String)
    fun downloadFile(url: String, fileName: String)
    fun setDocumentTitle(title: String)
}
