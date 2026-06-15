package com.techtest.countryexplorer.data.network.interceptor

import com.techtest.countryexplorer.BuildConfig
import com.techtest.countryexplorer.util.Constants.HEADER_ACCEPT
import com.techtest.countryexplorer.util.Constants.HEADER_AUTHORIZATION
import com.techtest.countryexplorer.util.Constants.MEDIATYPE_JSON
import com.techtest.countryexplorer.util.Constants.TOKEN_PREFIX
import jakarta.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor @Inject constructor(): Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val token = BuildConfig.COUNTRY_API_TOKEN
        val newRequest = if (token.isNotEmpty()) {
            originalRequest.newBuilder()
                .header(HEADER_AUTHORIZATION, "$TOKEN_PREFIX$token")
                .header(HEADER_ACCEPT, MEDIATYPE_JSON)
                .build()
        } else {
            originalRequest
        }
        return chain.proceed(newRequest)
    }
}