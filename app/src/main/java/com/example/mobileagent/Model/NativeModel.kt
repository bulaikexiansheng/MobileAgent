package com.example.mobileagent.Model

import com.example.mobileagent.Protocol.Communication.ModelConfig
import kotlinx.coroutines.Deferred

class NativeModel(): AgentModel(){
    override fun toModelConfig(): ModelConfig {
        TODO("Not yet implemented")
    }

    override fun getTag() = "NativeModel"

    override fun pipeline(prompt: String): Deferred<String> {
        TODO("Not yet implemented")
    }

    override fun release() {
        super.release()
    }
}
