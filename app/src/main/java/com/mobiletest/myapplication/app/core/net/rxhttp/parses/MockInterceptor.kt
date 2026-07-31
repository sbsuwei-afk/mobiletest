package com.mobiletest.myapplication.app.core.net.rxhttp.parses

import android.content.Context
import me.hgj.jetpackmvvm.ext.util.logA
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import java.io.IOException

class MockInterceptor(private val context: Context) : Interceptor {
    
    companion object {
        private const val ASSET_FILE_NAME = "booking.json" // JSON 文件名
        private const val ERROR_MESSAGE = "{\n" +
                "    \"data\": null,\n" +
                "    \"errorCode\": 1,\n" +
                "    \"errorMsg\": \"\"\n" +
                "}"
    }
    
    // 使用计数器记录请求次数
    private var requestCount = 0
    
    @Throws(IOException::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        // 增加请求计数
        requestCount++
        
        return if (requestCount == 1) {
            // 第一次请求返回错误
           Thread.sleep(3000)
            createErrorResponse()
        } else {
            // 后续请求返回本地 JSON
            createSuccessResponse()
        }
    }
    
    /**
     * 创建错误响应
     */
    private fun createErrorResponse(): Response {
        return Response.Builder()
            .code(500) // 服务器错误
            .message("Internal Server Error")
            .protocol(Protocol.HTTP_1_1)
            .request(okhttp3.Request.Builder().url("https://mock.api.com").build())
            .body(ERROR_MESSAGE.toResponseBody("application/json".toMediaTypeOrNull()))
            .addHeader("Content-Type", "application/json")
            .build()
    }
    
    /**
     * 创建成功响应（从 assets 读取 JSON）
     */
    private fun createSuccessResponse(): Response {
        val jsonContent = try {
            // 从 assets 读取 booking.json
            context.assets.open(ASSET_FILE_NAME).bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            e.printStackTrace()
            // 如果读取失败，返回默认错误
            ERROR_MESSAGE
        }

        return Response.Builder()
            .code(200) // 成功
            .message("OK")
            .protocol(Protocol.HTTP_1_1)
            .request(okhttp3.Request.Builder().url("https://mock.api.com").build())
            .body(jsonContent.toString().toResponseBody("application/json".toMediaTypeOrNull()))
            .addHeader("Content-Type", "application/json")
            .build()
    }
}