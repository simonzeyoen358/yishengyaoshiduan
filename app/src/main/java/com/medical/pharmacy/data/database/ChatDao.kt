package com.medical.pharmacy.data.database

import androidx.room.*
import com.medical.pharmacy.data.model.Chat
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    
    @Query("SELECT * FROM chats WHERE isActive = 1 ORDER BY lastMessageTime DESC")
    fun getAllChats(): Flow<List<Chat>>
    
    @Query("SELECT * FROM chats WHERE id = :chatId")
    suspend fun getChatById(chatId: String): Chat?
    
    @Query("SELECT * FROM chats WHERE patientId = :patientId AND isActive = 1")
    fun getChatsByPatient(patientId: String): Flow<List<Chat>>
    
    @Query("SELECT * FROM chats WHERE pharmacistId = :pharmacistId AND isActive = 1 ORDER BY lastMessageTime DESC")
    fun getChatsByPharmacist(pharmacistId: String): Flow<List<Chat>>
    
    @Query("SELECT * FROM chats WHERE doctorId = :doctorId AND isActive = 1 ORDER BY lastMessageTime DESC")
    fun getChatsByDoctor(doctorId: String): Flow<List<Chat>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChat(chat: Chat)
    
    @Update
    suspend fun updateChat(chat: Chat)
    
    @Delete
    suspend fun deleteChat(chat: Chat)
    
    @Query("UPDATE chats SET lastMessage = :message, lastMessageTime = :timestamp, unreadCount = unreadCount + 1 WHERE id = :chatId")
    suspend fun updateLastMessage(chatId: String, message: String, timestamp: Long = System.currentTimeMillis())
    
    @Query("UPDATE chats SET unreadCount = 0 WHERE id = :chatId")
    suspend fun markChatAsRead(chatId: String)
}
