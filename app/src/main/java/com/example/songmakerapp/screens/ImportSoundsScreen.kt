package com.example.songmakerapp.screens

import android.text.InputFilter
import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.lang.reflect.Type
import java.util.logging.Filter

@Composable
fun ImportSoundsScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize(),
        //.background(Color()),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        // this will contain the actual screen content it is currently centered
        Text(
            text = "Upload Audio",
            fontSize = 40.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black,
        )
        Text(
            text = "Have audio you want to use in your project? Select if it is a song or a sound effect then select the audio file you wish to add",
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black,
        )

        FileUpload()
    }
}
/**
 * Functionalities:
 * * onClick make the user select an mp3 file from their system to copy
 * to an internal location. ( Insure that proper file is being uploaded)
 * * Then create a new list on updated state for available sounds
 *
 * */
@Composable
@Preview
fun FileUpload(modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,


        // border styles for container
    ) {

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .weight(.50f),
            onClick = {/*TODO*/},
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.Green,
                disabledContentColor = Color.Gray,
                disabledContainerColor = Color.Black,
            )
            ) {
                Text("Song")
            }
        Spacer(modifier = Modifier.height(5.dp))
        Button(
            onClick = {/*TODO*/},
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White,
                disabledContentColor = Color.Gray,
                disabledContainerColor = Color.Black,
            ),
            modifier= Modifier
                .fillMaxWidth()
                .weight(.50f)
            ) {
                Text("Sound Effect")
            }
            // implement a search bar later
    }
}