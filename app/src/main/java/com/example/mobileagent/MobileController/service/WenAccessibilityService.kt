package com.example.mobileagent.MobileController.service

import ScreenUtils
import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.os.Message
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import androidx.annotation.RequiresApi
import com.example.mobileagent.Interact.SnapShot
import com.example.mobileagent.ui.MainActivity
import com.example.mobileagent.ui.abs.AbsBaseActivity


class WenAccessibilityService: AccessibilityService() {

    companion object {
        const val TAG = "WenAccessibilityService"
    }

    /**
     * 这个方法是我们用的最多的方法，我们会在这个方法里写大量的逻辑操作。
     * 通过对event的判断执行不同的操作
     * 当窗口发生的事件是我们配置监听的事件时,会回调此方法.会被调用多次
     */
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        Log.d(TAG, "onAccessibilityEvent() = ${event.toString()} ")
        event?.let {
            when(it.eventType){
                AccessibilityEvent.TYPE_VIEW_CLICKED -> {
                    Log.d(TAG, "检测到点击事件，来源包名: ${it.packageName}")
                    screenShot()
                }
            }
        }
    }

    /**
     * 当服务要被中断时调用，会被调用很多次
     */
    override fun onInterrupt() {
    }

    /**
     * 服务开启时，调用setServiceInfo();这个方法同样可以实现xml中的配置信息
     * 可以做一些开启后的操作比如点两下返回
     */
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onServiceConnected() {
        val info = AccessibilityServiceInfo()
        info.eventTypes = AccessibilityEvent.TYPES_ALL_MASK
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
        info.flags = AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
        setServiceInfo(info)
    }

    /**
     * 关闭服务时调用
     * 如果有资源记得释放
     */
    override fun onUnbind(intent: Intent?): Boolean {
        return super.onUnbind(intent)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    private fun screenShot(){
        takeScreenshot(0, applicationContext.mainExecutor, object : AccessibilityService.TakeScreenshotCallback {
            override fun onFailure(errorCode: Int) {
                Log.d(TAG, "onFailure: 截图失败：错误码：$errorCode")
            }

            override fun onSuccess(screenshot: ScreenshotResult) {
                Log.d(TAG, "onSuccess: 截图成功")
                SnapShot.latestScreenShot = Bitmap.createBitmap(
                    Bitmap.wrapHardwareBuffer(
                        screenshot.hardwareBuffer,
                        screenshot.colorSpace
                    )!!,
                    0, 0,
                    ScreenUtils.getScreenWidthPx(applicationContext),
                    ScreenUtils.getScreenHeightPx(applicationContext)
                )
                AbsBaseActivity.handler?.let { handler ->
                    val msg = handler.obtainMessage(MainActivity.SHOW_IMAGE)
                    handler.sendMessage(msg)
                }
            }
        })

    }

}