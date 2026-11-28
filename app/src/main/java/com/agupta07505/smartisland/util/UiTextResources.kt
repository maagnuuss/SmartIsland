package com.agupta07505.smartisland.util

import android.content.Context
import androidx.annotation.StringRes

/** Resolve user-facing text using the current application resources. */
internal object UiTextResources {
    @Volatile private var appContext: Context? = null
    fun initialize(context: Context) { appContext = context.applicationContext }
    fun text(@StringRes id: Int, fallback: String, vararg args: Any?): String {
        val context = appContext ?: return fallback
        return if (args.isEmpty()) context.getString(id) else context.getString(id, *args)
    }
}

internal fun uiText(@StringRes id: Int, fallback: String, vararg args: Any?): String =
    UiTextResources.text(id, fallback, *args)
