package com.mobiletest.myapplication.data.model.entity

import me.hgj.jetpackmvvm.util.BasePage

/**
 * 作者　: suwei
 * 时间　: 2020/11/18
 * 描述　: 玩Android 服务器返回的列表数据基类
 */
data class ApiPagerResponse<T>(
    var data: ArrayList<T>,
    var curPage: Int,
    var offset: Int,
    var over: Boolean,
    var pageCount: Int,
    var size: Int,
    var total: Int
) : BasePage<T>() {
    override fun getPageData() = data
    override fun isRefresh() = offset == 0
    override fun isEmpty() = data.isEmpty()
    override fun hasMore() = !over
}