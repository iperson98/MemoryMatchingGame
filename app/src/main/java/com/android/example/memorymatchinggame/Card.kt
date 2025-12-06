package com.android.example.memorymatchinggame

data class Card(
    val id: Int,
    val content: String,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)
