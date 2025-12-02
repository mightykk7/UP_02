package com.dignerdranch.anroid.up_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MoviesScreen : AppCompatActivity() {
    var key="3e8ee620"
    var url="http://img.omdbapi.com/?apikey=[$key]&"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)
    }
}