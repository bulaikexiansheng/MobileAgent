package com.example.mobileagent.Model

import com.example.mobileagent.Protocol.Communication.ModelConfig
import com.google.gson.annotations.SerializedName
import kotlinx.coroutines.Deferred


/**
 * 代表一个后端支持的模型信息
 * 使用 @SerializedName 确保 JSON 字段与属性正确映射。
 */
class BackendModel(
    val modelName: String,
    val modelId: String,
    val version: String,
    val description: String,
): AgentModel() {
    override fun toModelConfig(): ModelConfig {
        return ModelConfig(
            modelId = modelId,
            modelName = modelName,
            version = version,
            description = description
        )
    }

    override fun release() {
        TODO("Not yet implemented")
    }

    override fun getTag() = "BackendModel"

    override fun pipeline(prompt: String): Deferred<String> {
        TODO("Not yet implemented")
    }

}
