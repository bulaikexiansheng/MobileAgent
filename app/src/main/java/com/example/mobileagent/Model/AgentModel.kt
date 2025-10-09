package com.example.mobileagent.Model

import android.util.Log
import androidx.annotation.CallSuper
import com.example.mobileagent.LifeCycle.AgentLifeCycleListener
import com.example.mobileagent.Protocol.Communication.ModelConfig
import kotlinx.coroutines.Deferred

/**
 * agentModel抽象类
 */
abstract class AgentModel(
    var isReleased: Boolean=false,
    var isLoaded: Boolean=false
): AgentLifeCycleListener{

    /**
     * 回调监听
     */
    var callback: AgentLifeCycleListener? = null

    /**
     * 注册agent监听器
     */
    fun registerAgentListenerCallback(callback: AgentLifeCycleListener){
        this.callback = callback
    }

    /**
     * 移除agent监听器
     */
    fun unRegisterAgentListenerCallback(){
        this.callback = null
    }

    /**
     * model转config
     */
    abstract fun toModelConfig(): ModelConfig

    /**
     * 释放函数
     */
    @CallSuper
     open fun release(){
         isReleased = true
         isLoaded = false
         Log.d(getTag(), "release: 子类未提供具体实现，使用默认的释放方法")
     }

    /**
     * load：模型被加载后被调用
     */
    @CallSuper
    override fun onLoad(){
        callback?.onLoad()
        Log.d(getTag(), "onLoad: 模型已经加载")
    }

    open fun getTag() = "AgentModel"

    /**
     * reason：模型完成一次推理时调用
     */
    @CallSuper
    override fun onReason(){
        callback?.onReason()
        Log.d(getTag(), "onReason: 模型完成一次推理任务")
    }

    /**
     * release：模型被释放时调用
     */
    @CallSuper
    override fun onRelease(){
        callback?.onRelease()
        Log.d(getTag(), "onRelease: 模型被释放")
    }

    /**
     * 推理pipeline
     */
    abstract fun pipeline(prompt: String): Deferred<String>

}
