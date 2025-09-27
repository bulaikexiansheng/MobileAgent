package com.example.mobileagent.Model

import com.example.mobileagent.Protocol.Communication.ModelConfig
import com.google.gson.annotations.SerializedName




/**
 * 代表一个后端支持的模型信息
 * 使用 @SerializedName 确保 JSON 字段与属性正确映射。
 */
data class BackendModel(
    @SerializedName("model_name") val modelName: String,
    @SerializedName("model_id") val modelId: String,
    @SerializedName("version") val version: String,
    @SerializedName("description") val description: String
): AgentModel() {
    override fun toModelConfig(): ModelConfig {
        return ModelConfig(
            modelId = modelId,
            modelName = modelName,
            version = version,
            description = description
        )
    }
}
