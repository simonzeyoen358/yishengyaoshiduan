package com.medical.pharmacy.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey val id: String,
    val name: String,
    val age: Int,
    val gender: Gender,
    val phone: String? = null,
    val email: String? = null,
    val address: String? = null,
    val medicalHistory: String? = null,
    val allergies: String? = null,
    val emergencyContact: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

enum class Gender {
    MALE,
    FEMALE,
    OTHER
}
