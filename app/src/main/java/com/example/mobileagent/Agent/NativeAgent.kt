package com.example.mobileagent.Agent

import com.example.mobileagent.Agent.abs.Agent
import com.example.mobileagent.Model.AgentModel
import com.example.mobileagent.Model.ModelUtils
import com.example.mobileagent.Model.NativeModel

class NativeAgent: Agent() {
    override suspend fun loadAgentModel(targetModel: AgentModel): Boolean {
        return ModelUtils.loadNativeModel(targetModel as? NativeModel)
    }

}