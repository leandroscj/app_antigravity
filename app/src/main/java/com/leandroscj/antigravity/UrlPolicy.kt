package com.leandroscj.antigravity

import java.net.URI

object UrlPolicy {
    const val HOME_URL = "https://antigravity.google.com/remote"

    private val ALLOWED_HOST_SUFFIXES = listOf(
        "antigravity.google.com",
        "antigravity.google",
        "accounts.google.com",
        "accounts.youtube.com",
        "google.com",
        "gstatic.com",
        "googleapis.com",
        "googleusercontent.com"
    )

    fun shouldOpenInWebView(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        val uri = try {
            URI(url)
        } catch (_: Exception) {
            return false
        }

        val scheme = uri.scheme?.lowercase() ?: return false
        if (scheme != "https" && scheme != "http") {
            return false
        }

        val host = uri.host?.lowercase() ?: return false
        return ALLOWED_HOST_SUFFIXES.any { suffix ->
            host == suffix || host.endsWith(".$suffix")
        }
    }
}
