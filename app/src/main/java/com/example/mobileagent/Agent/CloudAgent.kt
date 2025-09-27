package com.example.mobileagent.Agent

import android.util.Log
import com.example.mobileagent.Agent.abs.Agent
import com.example.mobileagent.Model.AgentModel
import com.example.mobileagent.Model.ModelType
import com.example.mobileagent.Protocol.Communication.C2SRequest
import com.example.mobileagent.Protocol.Communication.CommunicationConstants
import com.example.mobileagent.Protocol.Communication.RetrofitClient
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json


class CloudAgent: Agent() {

    companion object{
        const val TAG = "CloudAgent"
    }

    override suspend fun loadAgentModel(targetModel: AgentModel) {
        val requestCode = CommunicationConstants.LOAD_MODEL
        val requestContent = CommunicationConstants.getRequestContent(requestCode)
        val request = C2SRequest(
            requestCode, requestContent, targetModel.toModelConfig()
        )
        Log.d(TAG, "loadAgentModel: ${Json.encodeToString(request)}")
        RetrofitClient.modelApiService.loadBackendModel(request)
    }
}