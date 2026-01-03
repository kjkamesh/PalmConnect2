package com.simats.palmconnect.app

import android.app.Activity
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.simats.palmconnect.app.ui.navigation.AppNavigation
import com.simats.palmconnect.app.ui.theme.PalmConnectTheme
import com.simats.palmconnect.app.util.LocaleHelper

class MainActivity : ComponentActivity() {

    companion object {
        var activity: Activity? = null

        fun recreateActivity() {
            activity?.recreate()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activity = this
        enableEdgeToEdge()
        setContent {
            PalmConnectTheme {
                AppNavigation()
            }
        }
    }

    override fun attachBaseContext(newBase: Context) {
        val sharedPref = newBase.getSharedPreferences("PalmConnect_Preferences", Context.MODE_PRIVATE)
        val languageCode = sharedPref.getString("language_code", "en") ?: "en"
        super.attachBaseContext(LocaleHelper.setLocale(newBase, languageCode))
    }

    override fun onDestroy() {
        super.onDestroy()
        activity = null
    }
}
