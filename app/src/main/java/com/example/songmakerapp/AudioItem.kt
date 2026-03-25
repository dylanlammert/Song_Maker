package com.example.songmakerapp

data class AudioItem(
    val name: String,
    val duration: String,
    val format: String,
    // initialize filepath so that you don't add to garbage data
    val filePath: String = "",
)
