package com.medical.pharmacy.ui.chat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.medical.pharmacy.databinding.ActivityChatBinding

class ChatActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityChatBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val chatId = intent.getStringExtra("chat_id")
        val participantName = intent.getStringExtra("participant_name") ?: "患者"
        
        // TODO: 加载聊天界面
    }
}
