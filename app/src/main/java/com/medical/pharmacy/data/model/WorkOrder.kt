package com.medical.pharmacy.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "work_orders")
data class WorkOrder(
    @PrimaryKey val id: String,
    val patientId: String,
    val pharmacistId: String? = null,
    val doctorId: String? = null,
    val type: WorkOrderType,
    val priority: WorkOrderPriority,
    val status: WorkOrderStatus,
    val description: String,
    val patientSymptoms: String? = null,
    val patientHistory: String? = null,
    val assignedAt: Long? = null,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class WorkOrderType {
    MEDICATION_REVIEW,
    PRESCRIPTION_DRAFT,
    PATIENT_CONSULTATION,
    FOLLOW_UP,
    EMERGENCY
}

enum class WorkOrderPriority {
    LOW,
    MEDIUM,
    HIGH,
    URGENT
}

enum class WorkOrderStatus {
    PENDING,
    ASSIGNED,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED
}
