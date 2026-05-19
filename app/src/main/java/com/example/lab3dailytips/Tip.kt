package com.example.lab3dailytips

data class Tip(
    val day: Int,
    val titleResId: Int,
    val descriptionResId: Int,
    val imageResId: Int,
    val fullTextResId: Int
)