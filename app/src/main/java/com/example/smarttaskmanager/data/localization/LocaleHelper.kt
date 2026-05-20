//package com.example.smarttaskmanager.data.localization
//
//import android.content.Context
//import android.content.res.Configuration
//import android.os.Build
//import java.util.Locale
//
//object LocaleHelper {
//
//    fun setLocale(context: Context, language: String): Context {
//        val locale = when (language) {
//            "Русский" -> Locale("ru")
//            else -> Locale("en")
//        }
//
//        Locale.setDefault(locale)
//
//        val config = Configuration(context.resources.configuration).apply {
//            setLocale(locale)
//            setLayoutDirection(locale)
//        }
//
//        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            context.createConfigurationContext(config)
//        } else {
//            @Suppress("DEPRECATION")
//            context.resources.updateConfiguration(config, context.resources.displayMetrics)
//            context
//        }
//    }
//}