package com.example.songmakerapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.songmakerapp.screens.HomeScreen
import com.example.songmakerapp.screens.ImportSoundsScreen
import kotlinx.coroutines.selects.select


@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    // create the list of navigation items
    val navItemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Import Sounds", Icons.Default.AddCircle),
        NavItem("Export Song", Icons.AutoMirrored.Filled.ExitToApp)
    )

    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
               navItemList.forEachIndexed { index, navItem ->
                   NavigationBarItem(
                       selected = selectedIndex == index,
                       onClick = { selectedIndex = index},
                       icon = {
                           Icon(imageVector = navItem.icon, contentDescription = "Icon")
                       },
                       label = {
                           Text(navItem.label)
                       }
                   )
               }
            }
        }
    ) { innerPadding ->
        ContentScreen(modifier = Modifier.padding(innerPadding), selectedIndex)

        // testing
        /*
        * innerPadding ->
            ContentScreen(modifier = Modifier.padding(innerPadding), selectedIndex)
        */
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier, selectedIndex : Int) {
    when(selectedIndex){
        0-> HomeScreen(modifier = modifier)
        1-> ImportSoundsScreen(modifier = modifier)
    }

}
