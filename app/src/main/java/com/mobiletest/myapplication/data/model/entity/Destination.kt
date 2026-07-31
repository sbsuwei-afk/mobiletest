package com.mobiletest.myapplication.data.model.entity

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize


@SuppressLint("ParcelCreator")
@Parcelize
data class Destination(
    val code: String,
    val displayName: String,
    val url: String
) : Parcelable