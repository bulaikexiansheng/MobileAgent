package com.example.mobileagent.Agent.abs

import android.util.Log
import com.example.mobileagent.Model.AgentModel
import com.example.mobileagent.Protocol.Communication.RetrofitClient

abstract class Agent(
    var supportedModels: List<AgentModel> = emptyList()
) {

    companion object{
        const val TAG = "Agent"
    }

    /**
     * 使用协程异步初始化
     */
    suspend fun initialize(){
        supportedModels = loadSupportedModels() ?: emptyList()
    }


    /**
     * 加载对应的agent模型，native or backend
     */
    abstract suspend fun loadAgentModel(targetModel: AgentModel)

    /**
     * 使用suspend函数处理异步网络请求
     */
    private suspend fun loadSupportedModels(): List<AgentModel>?{
        return try {
            val response = RetrofitClient.modelApiService.getSupportedModelList()
            if (response.isSuccess() && response.data != null){
                response.data
            } else {
                emptyList()
            }
        } catch (e: Exception){
            Log.d(TAG, "loadSupportedModels: ${e.message}")
            emptyList()
        }
    }
}