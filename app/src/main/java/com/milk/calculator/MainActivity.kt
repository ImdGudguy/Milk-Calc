package com.milk.calculator

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView

class MainActivity : Activity() {

    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ReminderScheduler.ensureChannel(this)

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }

        web = WebView(this)
        web.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true      // enables localStorage (all data stored locally)
            databaseEnabled = true
            allowFileAccess = true
        }
        web.webChromeClient = WebChromeClient()
        web.addJavascriptInterface(Bridge(), "MilkNative")
        web.loadUrl("file:///android_asset/index.html")
        setContentView(web)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }

    inner class Bridge {
        @JavascriptInterface
        fun setReminder(on: Boolean, time: String) {
            val p = getSharedPreferences("milk", MODE_PRIVATE)
            p.edit().putBoolean("rem_on", on).putString("rem_time", time).apply()
            if (on) ReminderScheduler.schedule(this@MainActivity, time)
            else ReminderScheduler.cancel(this@MainActivity)
        }

        @JavascriptInterface
        fun testNotification() {
            ReminderScheduler.notifyNow(this@MainActivity)
        }
    }
}
