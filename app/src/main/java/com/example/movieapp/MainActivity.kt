package com.example.movieapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val movieData = arrayOf(
            MyMovieData("Avatar 2", "2022", R.drawable.avatar),
            MyMovieData("Avatar 2", "2022", R.drawable.avatar),
            MyMovieData("Avatar 2", "2022", R.drawable.avatar),
            MyMovieData("Avatar 2", "2022", R.drawable.avatar),
            MyMovieData("Avatar 2", "2022", R.drawable.avatar),
            MyMovieData("Avatar 2", "2022", R.drawable.avatar)
        )

        val myMovieAdapter = MyMovieAdapter(movieData, this)
        recyclerView.adapter = myMovieAdapter
    }
}
