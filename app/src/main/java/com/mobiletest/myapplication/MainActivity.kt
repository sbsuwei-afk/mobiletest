package com.mobiletest.myapplication


import android.view.View
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.RecyclerView
import com.drake.brv.utils.setup
import com.mobiletest.myapplication.app.core.base.BasePageListActivity
import com.mobiletest.myapplication.data.vm.IntegralViewModel
import com.mobiletest.myapplication.databinding.ActivityMainBinding
import me.hgj.jetpackmvvm.core.data.ApiResult
import com.mobiletest.myapplication.data.model.entity.ApiPagerResponse
import com.mobiletest.myapplication.data.model.entity.Segment
import com.mobiletest.myapplication.databinding.ItemBookingBinding

import me.hgj.jetpackmvvm.ext.view.divider
import me.hgj.jetpackmvvm.ext.view.vertical
import me.hgj.jetpackmvvm.util.decoration.DividerOrientation


class MainActivity : BasePageListActivity<IntegralViewModel, ActivityMainBinding, Segment>() {

    override val showTitle = true



    override fun bindIncludeList() = mBind.include.root

    override fun provideRequest(
        isRefresh: Boolean,
        loadingXml: Boolean,
        forceRefresh: Boolean
    ): LiveData<ApiResult<ApiPagerResponse<Segment>>> {
        return mViewModel.getIntegralHistoryData(isRefresh, loadingXml, forceRefresh)
    }

    override fun setupAdapter(rv: RecyclerView) {
        rv.vertical().divider {
            setDivider(8,true)
            includeVisible = true
            orientation = DividerOrientation.VERTICAL
        }.setup {
            addType<Segment>(R.layout.item_booking)
            onBind {
                val model = getModel<Segment>()
                val binding = getBinding<ItemBookingBinding>()

                binding.itemIntegralhistoryTitle.text = model.originAndDestinationPair.destination.displayName
                binding.itemIntegralhistoryCount.text = model.id.toString()
                binding.itemIntegralhistoryDate.text = model.originAndDestinationPair.origin.displayName
            }
        }
    }

    override fun getLoadingView(): View? {
        return mBind.include.root
    }
}
