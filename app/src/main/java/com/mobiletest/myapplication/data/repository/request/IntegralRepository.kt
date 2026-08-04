package com.mobiletest.myapplication.data.repository.request


import com.mobiletest.myapplication.data.model.entity.ApiPagerResponse
import com.mobiletest.myapplication.data.model.entity.Segment
import com.mobiletest.myapplication.data.local.BookingCache
import com.mobiletest.myapplication.data.service.BookingService



object IntegralRepository {
    private val service = BookingService()
    private val cache = BookingCache()

    /**
     * Single source of truth for booking data.
     * Page one can use a non-expired disk cache; pull-to-refresh always fetches fresh mock data.
     */
    fun integralHistory(pageIndex: Int, forceRefresh: Boolean = false): ApiPagerResponse<Segment> {
        if (pageIndex == 1 && !forceRefresh) {
            cache.readValid()?.let { return it }
        }

        val response = service.getBookings(pageIndex)
        if (pageIndex == 1) cache.write(response)
        return response
    }
}
