package com.mobiletest.myapplication.data.model.entity

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize


@SuppressLint("ParcelCreator")
@Parcelize
data class Segment(
    var id: Int,
    var originAndDestinationPair: OriginAndDestinationPair
) : Parcelable