package com.mobiletest.myapplication.data.repository.request


import com.mobiletest.myapplication.app.core.net.NetUrl
import com.mobiletest.myapplication.data.model.entity.ApiPagerResponse
import com.mobiletest.myapplication.data.model.entity.Segment


import rxhttp.wrapper.coroutines.Await
import rxhttp.wrapper.param.RxHttp
import rxhttp.wrapper.param.toAwaitResponse



object IntegralRepository {



    fun integralHistory(pageIndex: Int): Await<ApiPagerResponse<Segment>> {
        return RxHttp.get(NetUrl.Project.PROJECT_TITLE,pageIndex)
            .toAwaitResponse()
    }

}

