package com.app.myorders.utils

import com.app.myorders.model.OrderModel
import com.app.myorders.model.OrderStatus

object DummyData {
    val orders = listOf(
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-83921",
            pickupLocation = "Gateway of India, Colaba, Mumbai",
            dropLocation = "Chhatrapati Shivaji Terminus, Fort, Mumbai",
            amount = 850.00,
            date = "May 23, 2026 at 11:30 AM",
            status = OrderStatus.COMPLETED
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-49281",
            pickupLocation = "Phoenix Palladium Mall, Lower Parel",
            dropLocation = "Bandra-Worli Sea Link, Bandra West",
            amount = 720.00,
            date = "May 22, 2026 at 06:15 PM",
            status = OrderStatus.BOOKED_AGAIN
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-10928",
            pickupLocation = "Mumbai Airport T1, Santacruz East",
            dropLocation = "Juhu Beach, Vile Parle West",
            amount = 1250.00,
            date = "May 21, 2026 at 09:00 AM",
            status = OrderStatus.CANCELLED
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-77382",
            pickupLocation = "Crawford Market, Dhobi Talao",
            dropLocation = "Marine Drive Promenade, Churchgate",
            amount = 450.00,
            date = "May 20, 2026 at 03:45 PM",
            status = OrderStatus.COMPLETED
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-54891",
            pickupLocation = "Lonavala Railway Station, Lonavala",
            dropLocation = "Khandala Sunset Point, Khandala",
            amount = 1800.00,
            date = "May 18, 2026 at 12:20 PM",
            status = OrderStatus.BOOKED_AGAIN
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-22918",
            pickupLocation = "Andheri Metro Station, Andheri East",
            dropLocation = "Versova Beach, Andheri West",
            amount = 380.00,
            date = "May 17, 2026 at 08:30 PM",
            status = OrderStatus.CANCELLED
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-99021",
            pickupLocation = "Navi Mumbai SEZ, Ulwe",
            dropLocation = "JNPT Terminal, Nhava Sheva",
            amount = 3200.00,
            date = "May 15, 2026 at 10:15 AM",
            status = OrderStatus.COMPLETED
        ),
        OrderModel(
            vehicleName = "Four Wheeler",
            orderId = "#ORD-33829",
            pickupLocation = "R-City Mall, Ghatkopar West",
            dropLocation = "Hiranandani Gardens, Powai",
            amount = 480.00,
            date = "May 14, 2026 at 02:10 PM",
            status = OrderStatus.COMPLETED
        )
    )
}
