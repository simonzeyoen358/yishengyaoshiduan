package com.medical.pharmacy.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chats")
data class Chat(
    @PrimaryKey val id: String,
    val patientId: String,
    val pharmacistId: String? = null,
    val doctorId: String? = null,
    val lastMessage: String? = null,
    val lastMessageTime: Long? = null,
    val unreadCount: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey val id: String,
    val chatId: String,
    val senderId: String,
    val senderType: SenderType,
    val content: String,
    val messageType: MessageType = MessageType.TEXT,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

enum class SenderType {
    PATIENT,
    PHARMACIST,
    DOCTOR
}

enum class MessageType {
    TEXT,
    IMAGE,
    FILE,
    VOICE
}
