package com.mobiletest.myapplication.app.core.net.rxhttp.parses

import com.google.gson.Gson
import com.mobiletest.myapplication.app.core.net.NetUrl

import me.hgj.jetpackmvvm.core.net.AppException

import com.mobiletest.myapplication.data.model.entity.ApiResponse
import me.hgj.jetpackmvvm.ext.util.logA
import okhttp3.Response
import rxhttp.wrapper.annotation.Parser
import rxhttp.wrapper.parse.TypeParser
import java.io.IOException
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type

/**
 *
 * 作者　: hegaojian
 * 时间　: 2020/11/2
 * 描述　: 这里是根据RxHttp实现的自定义解析器，对请求到的数据做了解包脱壳处理，该类项目build后RxHttp会自动生成对应的方法，比如
 * toAwaitResponse,toFlowResponse。 其中 @Parser(name = "Response")中的Response 等于 toAwaitXXX 和 toFlowResponse 中的XXX
 */

@Parser(name = "Response")
open class ResponseParser<T> : TypeParser<T> {

    protected constructor() : super()

    constructor(type: Type) : super(type)
    private val gson = Gson()
    @Throws(IOException::class)
    override fun onParse(response: Response): T {
        response.code
    //    val data: ApiResponse<T> = response.convertTo(ApiResponse::class, *types)
        val bodyString = response.body?.string() ?: ""

        // 1. 获取泛型 T 的实际类型
        val actualType = if (types.isNotEmpty()) types[0] else Any::class.java

        // 2. 动态构造 ApiResponse<T> 的 ParameterizedType
        val apiResponseType: Type = object : ParameterizedType {
            override fun getActualTypeArguments(): Array<Type> = arrayOf(actualType)
            override fun getRawType(): Type = ApiResponse::class.java
            override fun getOwnerType(): Type? = null
        }
        val data: ApiResponse<T> = gson.fromJson(bodyString, apiResponseType)
        var t = data.data //获取data字段
        data.logA("sbsuwei")
        if (t == null && types[0] == String::class.java || t == null && types[0] == Any::class.java) {
            t = "" as T
        }

        // errCode 不等于 SUCCESS_CODE，抛出异常
        if (data.errorCode != NetUrl.SUCCESS_CODE) {
            throw AppException(data.errorCode.toString(), data.errorMsg)
        }

        return t
    }

}