package com.pocketscanner.ui.detail

import android.os.Bundle
import androidx.navigation.NavArgs

data class DetailFragmentArgs(val scanId: String) : NavArgs {
    companion object {
        fun fromBundle(bundle: Bundle): DetailFragmentArgs {
            return DetailFragmentArgs(bundle.getString("scanId") ?: "")
        }
    }
}
