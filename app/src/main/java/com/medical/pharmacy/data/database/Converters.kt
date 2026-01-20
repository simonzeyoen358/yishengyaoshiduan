package com.medical.pharmacy.data.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.medical.pharmacy.data.model.*

class Converters {
    
    private val gson = Gson()

    @TypeConverter
    fun fromUserRole(value: UserRole): String {
        return value.name
    }

    @TypeConverter
    fun toUserRole(value: String): UserRole {
        return UserRole.valueOf(value)
    }

    @TypeConverter
    fun fromGender(value: Gender): String {
        return value.name
    }

    @TypeConverter
    fun toGender(value: String): Gender {
        return Gender.valueOf(value)
    }

    @TypeConverter
    fun fromPrescriptionStatus(value: PrescriptionStatus): String {
        return value.name
    }

    @TypeConverter
    fun toPrescriptionStatus(value: String): PrescriptionStatus {
        return PrescriptionStatus.valueOf(value)
    }

    @TypeConverter
    fun fromWorkOrderType(value: WorkOrderType): String {
        return value.name
    }

    @TypeConverter
    fun toWorkOrderType(value: String): WorkOrderType {
        return WorkOrderType.valueOf(value)
    }

    @TypeConverter
    fun fromWorkOrderPriority(value: WorkOrderPriority): String {
        return value.name
    }

    @TypeConverter
    fun toWorkOrderPriority(value: String): WorkOrderPriority {
        return WorkOrderPriority.valueOf(value)
    }

    @TypeConverter
    fun fromWorkOrderStatus(value: WorkOrderStatus): String {
        return value.name
    }

    @TypeConverter
    fun toWorkOrderStatus(value: String): WorkOrderStatus {
        return WorkOrderStatus.valueOf(value)
    }

    @TypeConverter
    fun fromSenderType(value: SenderType): String {
        return value.name
    }

    @TypeConverter
    fun toSenderType(value: String): SenderType {
        return SenderType.valueOf(value)
    }

    @TypeConverter
    fun fromMessageType(value: MessageType): String {
        return value.name
    }

    @TypeConverter
    fun toMessageType(value: String): MessageType {
        return MessageType.valueOf(value)
    }

    @TypeConverter
    fun fromMedicationList(value: List<Medication>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toMedicationList(value: String): List<Medication> {
        val listType = object : TypeToken<List<Medication>>() {}.type
        return gson.fromJson(value, listType)
    }
}
