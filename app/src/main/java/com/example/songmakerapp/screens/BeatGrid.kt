package com.example.songmakerapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// this will hold the grid for the song and the actual timing
@Composable
fun BeatGrid(modifier: Modifier = Modifier) {
    val stepCount = 16
    val scrollState = rememberScrollState()
    val currentTracks = listOf("Piano")

    Column(
        modifier = modifier
            .fillMaxSize()
            //.padding(12.dp)
    ) {

    }
}
