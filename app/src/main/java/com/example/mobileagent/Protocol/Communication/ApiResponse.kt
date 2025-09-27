package com.example.mobileagent.Protocol.Communication

data class ApiResponse<T> (
    val code: Int,
    val message: String,
    val data: T?
){
    fun isSuccess(): Boolean = code == CommunicationConstants.RESPONSE_SUCCESS
}