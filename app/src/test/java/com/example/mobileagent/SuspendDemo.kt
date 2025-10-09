package com.example.mobileagent

import kotlinx.coroutines.*
import java.time.LocalTime

// 用 suspend 修饰的函数
suspend fun fetchUserData(userId: String): String {
    println("${LocalTime.now()} - 开始获取用户 $userId 的数据...")

    // 模拟耗时的网络请求（2秒）
    delay(2000L) // delay 本身也是一个挂起函数

    println("${LocalTime.now()} - 用户 $userId 数据获取完成！")
    return "用户 ${userId}的详细信息"
}

// 另一个挂起函数
suspend fun processUserData(data: String): String {
    delay(1000L) // 模拟数据处理耗时
    return "处理后的: $data"
}

fun main() = runBlocking { // 创建一个协程作用域
    println("${LocalTime.now()} - 程序开始")

    // 在协程中调用挂起函数
    val userData = fetchUserData("123")
    val processedData = processUserData(userData)

    println("${LocalTime.now()} - 最终结果: $processedData")

    // 并发执行示例
    println("\n--- 并发执行示例 ---")
    val deferredResult1 = async { fetchUserData("456") }
    val deferredResult2 = async { fetchUserData("789") }

    val result1 = deferredResult1.await()
    val result2 = deferredResult2.await()

    println("${LocalTime.now()} - 并发结果: $result1, $result2")
}