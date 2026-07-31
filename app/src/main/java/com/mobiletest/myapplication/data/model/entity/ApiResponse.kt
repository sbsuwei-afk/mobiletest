package com.mobiletest.myapplication.data.model.entity



data class ApiResponse<T>(val errorCode: Int, val errorMsg: String, var data: T)
