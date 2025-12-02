package com.dignerdranch.anroid.up_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
    }
    fun Navigate(view: View){
        val intent = Intent(this,ChatListScreen::class.java)
        startActivity(intent)
        finish()
    }
    fun Navigate2(view: View){
        val intent = Intent(this,MoviesScreen::class.java)
        startActivity(intent)
        finish()
    }
}