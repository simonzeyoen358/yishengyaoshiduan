package com.medical.pharmacy.ui.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medical.pharmacy.data.model.Chat
import com.medical.pharmacy.data.repository.ChatRepository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

class ChatListViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _chats = MutableLiveData<List<Chat>>()
    val chats: LiveData<List<Chat>> = _chats

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _searchQuery = MutableLiveData<String>()
    val searchQuery: LiveData<String> = _searchQuery

    private var allChats: List<Chat> = emptyList()

    init {
        loadChats()
    }

    fun loadChats() {
        _isLoading.value = true

        viewModelScope.launch {
            try {
                // 这里假设当前用户是医生，实际应该根据登录用户角色选择不同的方法
                chatRepository.getChatsByDoctor("current_doctor_id").collect {
                    allChats = it
                    _chats.value = it
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                // 处理异常
                _isLoading.value = false
            }
        }
    }

    fun searchChats(query: String) {
        _searchQuery.value = query

        if (query.isEmpty()) {
            _chats.value = allChats
            return
        }

        val filteredChats = allChats.filter {
            // 这里假设Chat有一个title字段，实际应该根据Chat的数据结构调整
            // 例如搜索lastMessage或患者姓名等
            it.lastMessage?.contains(query, ignoreCase = true) ?: false
        }
        _chats.value = filteredChats
    }
}