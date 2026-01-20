package com.medical.pharmacy.data.repository

import com.medical.pharmacy.data.database.ChatDao
import com.medical.pharmacy.data.database.MessageDao
import com.medical.pharmacy.data.model.Chat
import com.medical.pharmacy.data.model.Message
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ChatRepository @Inject constructor(
    private val chatDao: ChatDao,
    private val messageDao: MessageDao
) {
    
    fun getAllChats(): Flow<List<Chat>> = chatDao.getAllChats()
    
    suspend fun getChatById(chatId: String): Chat? = chatDao.getChatById(chatId)
    
    fun getChatsByPatient(patientId: String): Flow<List<Chat>> = 
        chatDao.getChatsByPatient(patientId)
    
    fun getChatsByPharmacist(pharmacistId: String): Flow<List<Chat>> = 
        chatDao.getChatsByPharmacist(pharmacistId)
    
    fun getChatsByDoctor(doctorId: String): Flow<List<Chat>> = 
        chatDao.getChatsByDoctor(doctorId)
    
    suspend fun insertChat(chat: Chat) = chatDao.insertChat(chat)
    
    suspend fun updateChat(chat: Chat) = chatDao.updateChat(chat)
    
    suspend fun deleteChat(chat: Chat) = chatDao.deleteChat(chat)
    
    suspend fun updateLastMessage(chatId: String, message: String) = 
        chatDao.updateLastMessage(chatId, message)
    
    suspend fun markChatAsRead(chatId: String) = chatDao.markChatAsRead(chatId)
    
    // Message operations
    fun getMessagesByChat(chatId: String): Flow<List<Message>> = 
        messageDao.getMessagesByChat(chatId)
    
    suspend fun getMessageById(messageId: String): Message? = 
        messageDao.getMessageById(messageId)
    
    suspend fun insertMessage(message: Message) = messageDao.insertMessage(message)
    
    suspend fun updateMessage(message: Message) = messageDao.updateMessage(message)
    
    suspend fun deleteMessage(message: Message) = messageDao.deleteMessage(message)
    
    suspend fun markMessagesAsRead(chatId: String, currentUserId: String) = 
        messageDao.markMessagesAsRead(chatId, currentUserId)
    
    suspend fun getUnreadMessageCount(chatId: String, currentUserId: String): Int = 
        messageDao.getUnreadMessageCount(chatId, currentUserId)
}
