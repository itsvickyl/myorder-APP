package com.app.myorders.model

data class OrderModel(
    val vehicleName: String,
    val orderId: String,
    val pickupLocation: String,
    val dropLocation: String,
    val amount: Double,
    val date: String,
    val status: OrderStatus
)

enum class OrderStatus {
    COMPLETED,
    CANCELLED,
    BOOKED_AGAIN
}
