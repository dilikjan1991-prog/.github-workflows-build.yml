package com.syncstay.app.data.model

data class Property(
    val id: Long = 0,
    val name: String,
    val address: String = "",
    val airbnbIcalUrl: String = "",
    val bookingIcalUrl: String = "",
    val color: Long = 0xFF1565C0,
    val notes: String = "",
    val lastSync: Long = 0
)
