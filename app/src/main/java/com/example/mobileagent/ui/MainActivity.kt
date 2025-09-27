package com.example.mobileagent.ui

import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.util.Log
import android.view.View
import androidx.annotation.RequiresApi
import androidx.lifecycle.lifecycleScope
import com.example.mobileagent.Agent.CloudAgent
import com.example.mobileagent.Agent.abs.Agent
import com.example.mobileagent.Interact.SnapShot
import com.example.mobileagent.R
import com.example.mobileagent.databinding.ActivityMainBinding
import com.example.mobileagent.ui.abs.AbsBaseActivity
import kotlinx.coroutines.launch
import java.lang.ref.WeakReference

class MainActivity : AbsBaseActivity<ActivityMainBinding>() {

    companion object{
        const val SHOW_IMAGE = 1
    }

    class MainHandler(activity: MainActivity) : Handler(Looper.getMainLooper()) {
        private val activityRef = WeakReference(activity)

        override fun handleMessage(msg: Message) {
            val activity = activityRef.get() ?: return
            when(msg.what){
                SHOW_IMAGE -> {
                    SnapShot.latestScreenShot?.let { bitmap ->
                        activity.viewBinding.screenSnapIv.setImageBitmap(bitmap)
                    }
                }
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onStart() {
        super.onStart()
        handler = MainHandler(this)
    }

    override fun createViewBinding(): ActivityMainBinding {
        return ActivityMainBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewBinding.apply {
            screenSnapBtn.setOnClickListener(this@MainActivity)
            dataSendBtn.setOnClickListener(this@MainActivity)
        }
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun onClick(v: View?) {
        v?.id?.let { id ->
            when(id){
                R.id.screen_snap_btn -> handleSnapShot(v)
                R.id.data_send_btn -> sendDataToServer()
            }
        }
    }

    override fun onResume() {
        super.onResume()
    }

    private fun sendDataToServer(){
        val agent: Agent = CloudAgent()

        // 使用 lifecycleScope 启动协程，它的生命周期与 Activity 绑定
        lifecycleScope.launch {
            // 调用挂起的 initialize 方法，这会加载支持的模型列表
            agent.initialize()

            // 初始化完成后，你可以使用 supportedModel 列表
            val supportedModels = agent.supportedModels
            if (supportedModels.isNotEmpty()) {
                // 更新 UI，例如填充到 RecyclerView 或 Spinner
                Log.d(TAG, "支持的模型列表加载成功: ${supportedModels.size} 个模型")
                agent.loadAgentModel(supportedModels[0])
                // updateUiWithModels(supportedModels) // 这是一个你自己实现的方法
            } else {
                Log.w(TAG, "支持的模型列表为空或加载失败")
                // 显示空状态或重试选项
            }

        }
//        agent.loadAgentModel()
    }

    @RequiresApi(Build.VERSION_CODES.R)
    private fun handleSnapShot(v: View){
        Log.d(TAG, "handleSnapShot: 按钮被点击")
//        v.sendAccessibilityEvent(AccessibilityEvent.TYPE_VIEW_CLICKED)
    }
}