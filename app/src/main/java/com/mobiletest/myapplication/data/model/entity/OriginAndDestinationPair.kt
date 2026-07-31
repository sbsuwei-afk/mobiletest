package com.mobiletest.myapplication.data.model.entity

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize


@SuppressLint("ParcelCreator")
@Parcelize
data class OriginAndDestinationPair(
    var destination: Destination,
    var destinationCity: String,
    var origin: Origin,
    var originCity: String
) : Parcelable