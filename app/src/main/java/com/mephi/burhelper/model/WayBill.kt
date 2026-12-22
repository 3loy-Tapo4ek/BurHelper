package com.mephi.burhelper.model

import java.util.UUID

enum class WaybillStatus {
    OPEN,
    CLOSED
}

data class TripPoint(
    val odometer: Int,
    val hour: Int,
    val minute: Int
) {
    val formattedTime: String
        get() = "${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}"
}

data class Waybill(
    val driver: String,
    val senior: String,
    val medicine: String,
    val tech: String,
    val security: String,
    val responsible: String,
    val car: String,
    val regSign: String,
    val departure: TripPoint,
    val arrival: TripPoint? = null,
    val id: String = UUID.randomUUID().toString()
) {
    val status: WaybillStatus
        get() = if (arrival == null) WaybillStatus.OPEN else WaybillStatus.CLOSED
}