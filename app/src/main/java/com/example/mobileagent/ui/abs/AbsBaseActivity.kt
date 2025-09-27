package com.example.mobileagent.ui.abs

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.provider.Settings
import android.util.Log
import android.view.View.OnClickListener
import android.view.accessibility.AccessibilityManager
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding
import com.example.mobileagent.Interact.SnapShot
import com.example.mobileagent.ui.MainActivity
import com.example.mobileagent.ui.MainActivity.Companion.SHOW_IMAGE
import java.lang.ref.WeakReference

abstract class AbsBaseActivity<VB: ViewBinding> : AppCompatActivity(), OnClickListener {
    companion object{
        const val TAG = "AbsBaseActivity"
        var handler: Handler? = null

    }

    protected lateinit var viewBinding: VB

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = createViewBinding()
        setContentView(viewBinding.root)
//        ensureAccessibilityServiceOpen()
        initViews()
        Log.d(TAG, "onCreate: ${this.javaClass.simpleName}")
    }

    private fun ensureAccessibilityServiceOpen(){
        if (!isOpenAccessibilityServiced()){
            val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        } else {
            Log.d(TAG, "handleSnapShot: 已开启无障碍服务")
        }
    }

    /**
     * 创建viewbinding
     */
    protected abstract fun createViewBinding(): VB

    /**
     * 初始化视图和事件
     */
    protected abstract fun initViews()

    /**
     * 是否开启无障碍服务
     */
    protected fun isOpenAccessibilityServiced(): Boolean{
        var isStartAccessibilityServiceEnable = false
        val accessibilityManager = this.getSystemService(Context.ACCESSIBILITY_SERVICE) as? AccessibilityManager
        accessibilityManager?.let {
            val accessibilityServices =
                it.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK) as List<AccessibilityServiceInfo>
            for (info in accessibilityServices) {
                if (info.id.contains(this.packageName)) {
                    isStartAccessibilityServiceEnable = true;
                    Log.i(TAG, "已开启无障碍服务.");
                    break
                }
            }
        }

        return isStartAccessibilityServiceEnable

    }

}