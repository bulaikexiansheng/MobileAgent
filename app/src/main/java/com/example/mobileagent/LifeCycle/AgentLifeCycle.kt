package com.example.mobileagent.LifeCycle

/**
 * 一个Agent的生命周期
 */
interface AgentLifeCycleListener {
    fun onRelease()
    fun onReason()
    fun onLoad()
}