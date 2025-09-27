package com.example.mobileagent.Model

import com.example.mobileagent.Protocol.Communication.ModelConfig

abstract class AgentModel(){
    abstract fun toModelConfig(): ModelConfig
}
