package com.medical.pharmacy.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val username: String,
    val password: String,
    val name: String,
    val role: UserRole,
    val email: String? = null,
    val phone: String? = null,
    val avatar: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

enum class UserRole {
    PHARMACIST,
    DOCTOR
}
