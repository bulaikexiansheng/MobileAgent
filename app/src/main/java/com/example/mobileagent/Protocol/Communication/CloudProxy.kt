package com.example.mobileagent.Protocol.Communication

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ModelConfig(
    @SerialName("model_name") val modelName: String,
    @SerialName("model_id") val modelId: String,
    @SerialName("version") val version: String,
    @SerialName("description") val description: String
)

@Serializable
data class C2SRequest(
    @SerialName("request_code") val requestCode: String,
    @SerialName("request_content") val requestContent: String,
    @SerialName("model_config") val modelConfig: ModelConfig? = null
)

@Serializable
data class S2CResponse(
    val responseCode: Int,
    val responseContent: String
)
