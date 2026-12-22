package com.donordekat.app

import android.app.Application
import com.donordekat.app.data.LocalDb

class DonorDekatApp : Application() {
    override fun onCreate() {
        super.onCreate()
        LocalDb.init(this)
    }
}
