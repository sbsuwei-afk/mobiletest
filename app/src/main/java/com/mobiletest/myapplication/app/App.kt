package com.mobiletest.myapplication.app

import android.app.Application
import me.hgj.jetpackmvvm.core.JetpackMvvm
import me.hgj.jetpackmvvm.core.init.InitTaskManager
import com.mobiletest.myapplication.app.core.util.ThemeUtil
import com.mobiletest.myapplication.app.init.NetTask
import com.mobiletest.myapplication.app.init.WidgetTask
import me.hgj.jetpackmvvm.ext.util.isMainProcess

/**
 * 作者　: hegaojian
 * 时间　: 2019/12/23
 * 描述　:
 */

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        if (isMainProcess()){
            // 只在主进程初始化 SDK
            JetpackMvvm.init(this)
            //启动初始化任务
            InitTaskManager
                .register(NetTask())

                .register(WidgetTask())
                .execute(this)
            ThemeUtil.changeTheme()
        }
    }
}
