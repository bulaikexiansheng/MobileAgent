package com.example.mobileagent.Protocol.Communication

import retrofit2.http.Query

/**
 * 通信原语
 */
class CommunicationConstants {
    companion object{
        // ****************** region 请求码 *******************

        /**
         * 模型加载
         */
        const val LOAD_MODEL = "LOAD"

        /**
         * 查询支持模型
         */
        const val QUERY_MODEL = "QUERY"

        /**
         * 切换模型
         */
        const val CHANGE_MODEL = "CHANGE"

        /**
         * 释放模型
         */
        const val RELEASE_MODEL = "RELEASE"

        /**
         * 发送prompt
         */
        const val SENT_PROMPT = "PROMPT"

        /**
         * 请求码转请求内容
         */
        private val requestCode2Content = mapOf<String, String>(
            LOAD_MODEL to "load_selected_model",
            QUERY_MODEL to "query_supported_model",
            CHANGE_MODEL to "change_selected_model",
            RELEASE_MODEL to "release_selected_model",
            SENT_PROMPT to "send_prompt"
        )

        /**
         * 根据请求码获取对应的内容描述
         * @param requestCode 请求码
         * @return 对应的内容描述，如果码不存在则返回"unknown_request"
         */
        fun getRequestContent(requestCode: String): String{
            return requestCode2Content[requestCode] ?: "unknow request"
        }

        // ****************** region 响应码 *******************
        const val QUERY_SUCCESS = 200
        const val QUERY_FAILED = 400
        const val LOAD_SUCCESS = 201
        const val LOAD_FAILED = 401
        const val CHANGE_SUCCESS = 202
        const val CHANGE_FAILED = 402
        const val RELEASE_SUCCESS = 203
        const val RELEASE_FAILED = 403
        const val PROMPT_SUCCESS = 204
        const val PROMPT_FAILED = 404

        private val responseCode2Content = mapOf<Int, String>(
            QUERY_SUCCESS to "Query Success",
            QUERY_FAILED to "Query Failed",
            LOAD_SUCCESS to "Load Success",
            LOAD_FAILED to "Load Failed",
            CHANGE_SUCCESS to "Change Success",
            CHANGE_FAILED to "Change Failed",
            RELEASE_FAILED to "Release Failed",
            RELEASE_SUCCESS to "Release Success",
            PROMPT_FAILED to "Prompt Failed",
            PROMPT_SUCCESS to "Prompt Success"
        )

        /**
         * 根据响应码获取对应的内容描述
         * @param responseCode 响应码
         * @return 对应的内容描述，如果码不存在则返回"unknown_response"
         */
        fun getResponseContent(responseCode: Int): String{
            return responseCode2Content[responseCode] ?: "unknow response"
        }
    }
}