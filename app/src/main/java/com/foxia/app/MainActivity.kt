package com.foxia.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView

// FoxInterface: casca fina. A Fox 3D vive em assets/www (Three.js).
class MainActivity : Activity() {
    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.allowFileAccess = false // não afeta file:///android_asset
        setContentView(web)
        web.loadUrl("file:///android_asset/www/index.html")
    }

    // Economia de bateria: pausa o 3D quando o app sai da tela.
    override fun onPause() { web.onPause(); super.onPause() }
    override fun onResume() { super.onResume(); web.onResume() }
    override fun onDestroy() { web.destroy(); super.onDestroy() }
}
