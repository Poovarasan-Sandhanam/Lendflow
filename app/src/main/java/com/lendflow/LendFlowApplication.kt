package com.lendflow

import android.app.Application
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeApplicationEntryPoint.loadReactNative
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost

/**
 * Process-wide entry point, created before any Activity.
 *
 * Sets up React Native for [com.lendflow.feature.reactnative.ReactNativeActivity]. Phase 3 annotates it with @HiltAndroidApp so Hilt can build the
 * application-scoped dependency graph here.
 */
class LendFlowApplication : Application(), ReactApplication {

    // Lazy: the JavaScript runtime only starts when a React Native screen first opens.
    override val reactHost: ReactHost by lazy {
        getDefaultReactHost(context = applicationContext, packageList = PackageList(this).packages)
    }

    override fun onCreate() {
        super.onCreate()
        loadReactNative(this)
    }
}
