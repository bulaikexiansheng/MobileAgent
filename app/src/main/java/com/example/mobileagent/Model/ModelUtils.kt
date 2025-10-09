package com.example.mobileagent.Model

import com.example.mobileagent.Protocol.Communication.C2SRequest
import com.example.mobileagent.Protocol.Communication.CommunicationConstants
import com.example.mobileagent.Protocol.Communication.RetrofitClient
import android.util.Log
import kotlinx.serialization.SerializationException
import okio.IOException
import java.net.SocketTimeoutException

object ModelUtils {

    /**
     * 当前正在运行的模型，仅支持一个，否则
     */
    var currentModel: AgentModel? = null

    const val TAG = "ModelUtils"

    suspend fun releaseBackendModel(agentModel: AgentModel): Boolean{
        agentModel.release()
        return agentModel.isReleased
    }


    /**
     * Query: 获取后端支持的模型
     */
    suspend fun queryModelsFromServer(): List<BackendModel>{
        try {
            val response = RetrofitClient.modelApiService.querySupportedModelList()
            if (response.isQuerySuccess()){
                return response.data ?: emptyList()
            }
        } catch (e: IOException){
            e.printStackTrace()
        } catch (e: SocketTimeoutException){
            e.printStackTrace()
        } catch (e: Exception){
            e.printStackTrace()
        }
        return emptyList()
    }

    /**
     * Query: 获得全端的模型，包括后端和前端
     */
    suspend fun queryAllModels(): List<AgentModel>{
        return queryNativeModels() + queryModelsFromServer()
    }

    /**
     * todo: 待本地部署好模型后在实现该方法
     */
    suspend fun queryNativeModels(): List<NativeModel>{
        return emptyList()
    }

    /**
     * TODO: 加载本地模型
     */
     suspend fun loadNativeModel(selectedModel: NativeModel?): Boolean{
        return true
    }

    /**
     * 加载服务端模型
     */
    suspend fun loadBackendModel(selectedModel: BackendModel?): Boolean{
        selectedModel ?: return false
        try {
            val requestCode = CommunicationConstants.LOAD_MODEL
            val requestContent = CommunicationConstants.getRequestContent(requestCode)
            val request = C2SRequest(
                requestCode, requestContent, selectedModel.toModelConfig()
            )
            val response = RetrofitClient.modelApiService.loadBackendModel(request)
            return response.isLoadedSuccess()
        } catch (e: SerializationException) {
            e.printStackTrace()
        } catch (e: IllegalArgumentException){
            e.printStackTrace()
        } catch (e: SocketTimeoutException){
            e.printStackTrace()
        } catch (e: IOException){
            e.printStackTrace()
        } catch (e: Exception){
            e.printStackTrace()
        }
        return false
    }

    /**
     * 加载选择的模型
     */
    suspend fun loadSelectedModel(selectedModel: AgentModel): Boolean{
        val isSuccessful =  when(selectedModel){
            is NativeModel -> loadNativeModel(selectedModel)
            is BackendModel -> loadBackendModel(selectedModel)
            else -> {
                Log.d(TAG, "loadSelectedModel: 暂不支持该模型类型 ${selectedModel.javaClass}")
                false
            }
        }
        if (isSuccessful){
            currentModel = selectedModel
            selectedModel.onLoad()
        }
        return isSuccessful
    }


}