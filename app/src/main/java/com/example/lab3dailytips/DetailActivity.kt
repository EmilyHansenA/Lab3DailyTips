package com.example.lab3dailytips

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_detail)

        val detailImage: ImageView = findViewById(R.id.detailImage)

        val detailTitle: TextView = findViewById(R.id.detailTitle)

        val detailText: TextView = findViewById(R.id.detailText)

        val titleResId = intent.getIntExtra("title", 0)

        val textResId = intent.getIntExtra("text", 0)

        val imageResId = intent.getIntExtra("image", 0)

        detailTitle.setText(titleResId)

        detailText.setText(textResId)

        detailImage.setImageResource(imageResId)
    }
}