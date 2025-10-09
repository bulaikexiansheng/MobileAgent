package com.example.mobileagent.Protocol.Communication

import com.example.mobileagent.Model.BackendModel
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


interface ModelApiService {

    /**
     * 从后端拉取支持的Agent模型列表
     * 返回类型被ApiResponse包装，并且直接返回数据对象，无需call。
     * 使用suspend关键字支持协程异步调用
     */
    @GET("api/agent_model/query")
    suspend fun querySupportedModelList(): ApiResponse<List<BackendModel>>

    @POST("api/agent_model/load/")
    suspend fun loadBackendModel(
        @Body request: C2SRequest
    ): ApiResponse<S2CResponse>

    @POST("api/agent_model/change/")
    suspend fun changeBackendModel(
        @Body request: C2SRequest
    ): ApiResponse<S2CResponse>

    @POST("api/agent_model/release/")
    suspend fun releaseBackendModel(
        @Body request: C2SRequest
    ): ApiResponse<S2CResponse>
}