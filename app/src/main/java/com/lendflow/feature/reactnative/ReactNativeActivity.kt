package com.lendflow.feature.reactnative

import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.defaults.DefaultReactActivityDelegate

/** Hosts the React Native component registered as "LendFlowDemo" in index.js. */
class ReactNativeActivity : ReactActivity() {
    override fun getMainComponentName(): String = "LendFlowDemo"

    override fun createReactActivityDelegate(): ReactActivityDelegate =
        DefaultReactActivityDelegate(this, mainComponentName)
}
