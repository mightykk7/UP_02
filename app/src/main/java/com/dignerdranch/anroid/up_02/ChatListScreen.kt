package com.dignerdranch.anroid.up_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView

class ChatListScreen : AppCompatActivity() {
    private lateinit var chatslist: ListView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)
        chatslist = findViewById(R.id.chats_list)
        val items = arrayOf("Lucifer", "The Witcher", "LOST", "The Magicians")
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1, items)
        chatslist.adapter = adapter
    }
}