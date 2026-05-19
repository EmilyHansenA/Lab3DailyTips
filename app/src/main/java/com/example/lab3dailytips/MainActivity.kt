package com.example.lab3dailytips

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        val tips = mutableListOf<Tip>()

        for (i in 1..30) {

            val titleResId = resources.getIdentifier(
                "tip${i}_title",
                "string",
                packageName
            )

            val descriptionResId = resources.getIdentifier(
                "tip${i}_description",
                "string",
                packageName
            )

            val fullTextResId = resources.getIdentifier(
                "tip${i}_full",
                "string",
                packageName
            )

            val imageResId = when ((i - 1) % 5) {
                0 -> R.drawable.tip1
                1 -> R.drawable.tip2
                2 -> R.drawable.tip3
                3 -> R.drawable.tip4
                else -> R.drawable.tip5
            }

            tips.add(
                Tip(
                    i,
                    titleResId,
                    descriptionResId,
                    imageResId,
                    fullTextResId
                )
            )
        }

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = TipAdapter(tips) { tip ->

            val intent = Intent(this, DetailActivity::class.java)

            intent.putExtra("title", tip.titleResId)

            intent.putExtra("text", tip.fullTextResId)

            intent.putExtra("image", tip.imageResId)

            startActivity(intent)
        }
    }
}