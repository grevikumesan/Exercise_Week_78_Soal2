package com.example.exercise_78soal2.ui.soal2.route

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.exercise_78soal2.ui.soal2.view.AlbumDetailScreen
import com.example.exercise_78soal2.ui.soal2.view.ArtistScreen

enum class AppView(val title: String) {
    Artist("Artist Explorer"),
    AlbumDetail("Album Detail")
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AppRoute() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val currentView = when {
        currentRoute?.startsWith("artist") == true -> AppView.Artist
        currentRoute?.startsWith("album_detail") == true -> AppView.AlbumDetail
        else -> AppView.Artist
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(currentView.title) },
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "artist/Radiohead",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "artist/{artistName}") { backStackEntry ->
                val artistName = backStackEntry.arguments?.getString("artistName") ?: "Radiohead"
                ArtistScreen(
                    artistName = artistName,
                    navController = navController
                )
            }

            composable(route = "album_detail/{albumId}") { backStackEntry ->
                val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
                AlbumDetailScreen(albumId = albumId)
            }
        }
    }
}