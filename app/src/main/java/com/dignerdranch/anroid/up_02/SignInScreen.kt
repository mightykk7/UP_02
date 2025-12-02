package com.dignerdranch.anroid.up_02

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import android.content.SharedPreferences

class SignInScreen : AppCompatActivity() {
    private lateinit var email:EditText
    private lateinit var password:EditText
    private lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in_screen)
        sharedPreferences = getSharedPreferences("NAME", Context.MODE_PRIVATE)
        email = findViewById(R.id.emails)
        password = findViewById(R.id.password)
    }
    fun Login(view: View){
        if(email.text.isNotEmpty()&&  password.text.isNotEmpty()){
            if (password.text.length < 8){
                Toast.makeText(this, "Пароль должен быть минимум из 8 символов", Toast.LENGTH_SHORT).show()
                return
            }
            intent = Intent(this,MainScreen::class.java)
            startActivity(intent)
        }
        else{
            Toast.makeText(this, "Введите данные", Toast.LENGTH_SHORT).show()
        }
    }
}