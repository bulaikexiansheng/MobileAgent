package com.example.mobileagent.Protocol.Communication

import android.webkit.CookieManager
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8000/"

    /**
     * 创建日志拦截器，用于输出网络请求的详细信息（开发阶段非常有用）
     */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // 打印请求和响应的Body
    }

    /**
     * 配置OkHttpClient
     */
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    /**
     * 创建Retrofit实例
     */
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder().baseUrl(BASE_URL)
            .client(okHttpClient).addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * 对外提供ModelApiService实例
     */
    val modelApiService: ModelApiService by lazy {
        retrofit.create(ModelApiService::class.java)
    }
}