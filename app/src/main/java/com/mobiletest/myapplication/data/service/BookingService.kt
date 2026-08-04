package com.mobiletest.myapplication.data.service

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mobiletest.myapplication.data.model.entity.ApiPagerResponse
import com.mobiletest.myapplication.data.model.entity.ApiResponse
import com.mobiletest.myapplication.data.model.entity.Segment
import me.hgj.jetpackmvvm.core.appContext

/** Service layer that supplies the mock booking response. */
class BookingService(
    private val gson: Gson = Gson()
) {
    fun getBookings(pageIndex: Int): ApiPagerResponse<Segment> {
        val json = appContext.assets.open(ASSET_FILE_NAME).bufferedReader().use { it.readText() }
        val type = object : TypeToken<ApiResponse<ApiPagerResponse<Segment>>>() {}.type
        val response: ApiResponse<ApiPagerResponse<Segment>> = gson.fromJson(json, type)
        check(response.errorCode == 0) { response.errorMsg.ifBlank { "Mock booking service failed" } }

        return response.data.apply {
            curPage = pageIndex
            offset = if (pageIndex == 1) 0 else (pageIndex - 1) * size
            over = true
        }
    }

    private companion object {
        const val ASSET_FILE_NAME = "booking.json"
    }
}
