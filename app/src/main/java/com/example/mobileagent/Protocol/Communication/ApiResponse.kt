package com.example.mobileagent.Protocol.Communication

data class ApiResponse<T> (
    val code: Int,
    val message: String,
    val data: T?
){
    fun isQuerySuccess(): Boolean = code == CommunicationConstants.QUERY_SUCCESS
    fun isQueryFailed(): Boolean = code == CommunicationConstants.QUERY_FAILED
    fun isLoadedFailed(): Boolean = code == CommunicationConstants.LOAD_FAILED
    fun isLoadedSuccess(): Boolean = code == CommunicationConstants.LOAD_SUCCESS
    fun isChangeFailed(): Boolean = code == CommunicationConstants.CHANGE_FAILED
    fun isChangeSuccess(): Boolean = code == CommunicationConstants.CHANGE_SUCCESS
}