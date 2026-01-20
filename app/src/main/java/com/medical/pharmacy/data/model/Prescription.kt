package com.medical.pharmacy.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prescriptions")
data class Prescription(
    @PrimaryKey val id: String,
    val patientId: String,
    val pharmacistId: String,
    val doctorId: String? = null,
    val medications: List<Medication>,
    val diagnosis: String,
    val instructions: String,
    val status: PrescriptionStatus,
    val prescriptionType: PrescriptionType = PrescriptionType.OUTPATIENT,
    val isHighRisk: Boolean = false,
    val pharmacistNotes: String? = null,
    val doctorNotes: String? = null,
    val digitalSignature: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class Medication(
    val name: String,
    val dosage: String,
    val frequency: String,
    val duration: String,
    val quantity: Int,
    val instructions: String? = null
)

enum class PrescriptionStatus {
    DRAFT,
    PENDING_REVIEW,
    DOCTOR_REVIEW,
    APPROVED,
    REJECTED,
    CANCELLED,
    COMPLETED
}

enum class PrescriptionType {
    OUTPATIENT,
    INPATIENT,
    HOME,
    PHARMACY
}
