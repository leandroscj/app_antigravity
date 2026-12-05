package com.leandroscj.antigravity

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UrlPolicyTest {

    @Test
    fun antigravityRemoteUrlOpensInWebView() {
        assertTrue(UrlPolicy.shouldOpenInWebView("https://antigravity.google.com/remote"))
        assertTrue(UrlPolicy.shouldOpenInWebView("https://antigravity.google/"))
    }

    @Test
    fun googleAuthUrlsOpenInWebView() {
        assertTrue(UrlPolicy.shouldOpenInWebView("https://accounts.google.com/signin"))
        assertTrue(UrlPolicy.shouldOpenInWebView("https://www.gstatic.com/something"))
    }

    @Test
    fun externalAndNonHttpUrlsOpenExternally() {
        assertFalse(UrlPolicy.shouldOpenInWebView("https://github.com/leandroscj/app_antigravity"))
        assertFalse(UrlPolicy.shouldOpenInWebView("mailto:user@example.com"))
        assertFalse(UrlPolicy.shouldOpenInWebView(""))
        assertFalse(UrlPolicy.shouldOpenInWebView(null))
    }
}
