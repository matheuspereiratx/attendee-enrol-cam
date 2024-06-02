package com.example.event.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("attendee-enrol-cam", "engine ready=$ok ($message)") }
    }
}
