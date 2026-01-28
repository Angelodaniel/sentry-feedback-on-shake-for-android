package com.example.androidshakeexample

import android.app.Application
import io.sentry.android.core.SentryAndroid

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        SentryAndroid.init(this) { options ->
            options.dsn = BuildConfig.SENTRY_DSN
            options.isDebug = true

            // Performance Monitoring - 100% of transactions
            options.tracesSampleRate = 1.0

            // Session Replay - capture all sessions and errors
            options.experimental.sessionReplay.sessionSampleRate = 1.0
            options.experimental.sessionReplay.onErrorSampleRate = 1.0

            // Enable automatic breadcrumbs (logs) - enabled by default but explicit here
            options.isEnableAutoSessionTracking = true
            options.isEnableUserInteractionBreadcrumbs = true
            options.isEnableUserInteractionTracing = true
            options.isEnableActivityLifecycleBreadcrumbs = true
            options.isEnableAppLifecycleBreadcrumbs = true
            options.isEnableSystemEventBreadcrumbs = true
            options.isEnableAppComponentBreadcrumbs = true
            options.isEnableNetworkEventBreadcrumbs = true
        }
    }
}
