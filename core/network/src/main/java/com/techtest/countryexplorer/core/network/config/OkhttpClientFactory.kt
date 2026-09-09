package com.techtest.countryexplorer.core.network.config

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

object OkhttpClientFactory {
    fun create(interceptors: List<Interceptor>): OkHttpClient = OkHttpClient.Builder().apply {
        interceptors.forEach { addInterceptor(it) }
        connectTimeout(NetworkConfig.TIMEOUT_SECONDS, TimeUnit.SECONDS)
        readTimeout(NetworkConfig.TIMEOUT_SECONDS, TimeUnit.SECONDS)

    }.build()
}
