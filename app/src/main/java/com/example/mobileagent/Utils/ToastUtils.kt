package com.example.mobileagent.Utils

import android.content.Context
import android.widget.Toast

object ToastUtils {
    private var instance: Toast? = null

    /**
     *  展示短文本Toast
     */
    fun displayShortText(context: Context, content: String){
        instance?.cancel()
        instance = Toast.makeText(context, content, Toast.LENGTH_SHORT)
        instance?.show()
    }

    /**
     * 展示长文本Toast
     */
    fun displayLongText(context: Context, content: String){
        instance?.cancel()
        instance = Toast.makeText(context, content, Toast.LENGTH_LONG)
        instance?.show()
    }

    /**
     * 关闭当前的toast
     */
    fun cancel(){
        instance?.cancel()
    }
}