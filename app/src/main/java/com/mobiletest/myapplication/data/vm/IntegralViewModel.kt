package com.mobiletest.myapplication.data.vm

import me.hgj.jetpackmvvm.base.vm.BaseViewModel
import me.hgj.jetpackmvvm.core.data.request
import com.mobiletest.myapplication.data.repository.request.IntegralRepository
import me.hgj.jetpackmvvm.core.net.LoadingType

/**
 * 作者　: hegaojian
 * 时间　: 2020/3/10
 * 描述　:
 */
class IntegralViewModel : BaseViewModel() {




    private var pageNo = 1



    fun getIntegralHistoryData(
        refresh: Boolean = true,
        loadingXml: Boolean = false,
        forceRefresh: Boolean = false
    ) = request {
        if(refresh){
            pageNo = 1
        }
        onRequest{
            IntegralRepository.integralHistory(pageNo, forceRefresh).also { pageNo++ }


        }
        loadingType = if(loadingXml) LoadingType.LOADING_XML else LoadingType.LOADING_NULL
    }



}
