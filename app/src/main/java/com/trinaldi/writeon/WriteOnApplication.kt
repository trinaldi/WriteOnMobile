package com.trinaldi.writeon

import android.app.Application
import com.trinaldi.writeon.data.local.TokenManager
import com.trinaldi.writeon.data.remote.ApiService
import com.trinaldi.writeon.data.remote.RetrofitClient

class WriteOnApplication : Application() {

    lateinit var apiService: ApiService
        private set

    lateinit var tokenManager: TokenManager
        private set

    override fun onCreate() {
        super.onCreate()

        tokenManager = TokenManager(applicationContext)

        apiService = RetrofitClient.createApiService(tokenManager)
    }
}