package com.mobiletest.myapplication.data.model.entity

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize


@SuppressLint("ParcelCreator")
@Parcelize
data class Origin(
    var code: String,
    var displayName: String,
    var shareUser: String,
    var superChapterName: String,
    var chapterName: String,
    var url: String
) : Parcelable