package com.mobiletest.myapplication.data.model.entity

data class bookingResponse(
    val canIssueTicketChecking: Boolean,
    val duration: Int,
    val expiryTime: String,
    val segments: List<Segment>,
    val shipReference: String,
    val shipToken: String
)