package com.example.mobileagent.Protocol.Communication

/**
 * 通信原语
 */
class CommunicationConstants {
    companion object{
        // ****************** region 请求码 *******************
        const val LOAD_MODEL = 100

        private val requestCode2Content = mapOf<Int, String>(
            LOAD_MODEL to "load_model"
        )

        /**
         * 根据请求码获取对应的内容描述
         * @param requestCode 请求码
         * @return 对应的内容描述，如果码不存在则返回"unknown_request"
         */
        fun getRequestContent(requestCode: Int): String{
            return requestCode2Content[requestCode] ?: "unknow request"
        }

        // ****************** region 响应码 *******************
        const val RESPONSE_SUCCESS = 200
        const val RESPONSE_FAILED = -1

        private val responseCode2Content = mapOf<Int, String>(
            RESPONSE_SUCCESS to "success",
            RESPONSE_FAILED to "failed"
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