package com.example.songmakerapp.screens
import android.annotation.SuppressLint
import android.graphics.drawable.Icon
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.songmakerapp.NavItem


@Composable
fun HomeScreen(modifier: Modifier = Modifier){
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),


    ){
        Column(
            // previous issue was passing down modifier list; to fix call the Modifier object
            // not the modifier list
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            // this will contain the grid for the actual audio time

            // this will contain the actual screen content it is currently centered

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)

            ) {BeatGrid(modifier = Modifier)}
            Column(
                verticalArrangement = Arrangement.Bottom
            ) { PlayControls(modifier = Modifier)}

        }

    }

}
/**
* @Brief this is the ui to set up the play button
* @params
* */
@Composable
fun PlayControls(
    //param list
    modifier: Modifier = Modifier,
    // boolean to check if it is playing
    isPlaying : Boolean = false,
    // function to change state of isPlaying
    onPlayPause : () -> Unit = {},
    // undo the last placement of music
    onUndo: () -> Unit = {},
    // boolean to check if metronome is playing
    isMetronomeOn : Boolean = false,
    // function to change state of metronome
    onStartStop: () -> Unit = {},
    bpm: Int = 120,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            //.navigationBarsPadding()
    ) {
        // create a top border for play controls
        HorizontalDivider(
            color = Color.Blue,
            thickness = 1.dp,
        )
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
            //.navigationBarsPadding(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically,
        ){
            // Undo Button
            IconButton(onClick = onUndo) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Undo Button",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

            // Play / Pause button
            IconButton(onClick = onPlayPause) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Play Button",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

            // Metronome
            IconButton(onClick = onStartStop) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Metronome",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

        }
    }

}

