package com.example.exercise_78soal2.ui.soal2.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.exercise_78soal2.data.container.AppContainer
import com.example.exercise_78soal2.ui.soal2.viewmodel.AlbumDetailUiState
import com.example.exercise_78soal2.ui.soal2.viewmodel.AlbumDetailViewModel
import com.example.exercise_78soal2.ui.soal2.viewmodel.AlbumDetailViewModelFactory


@Composable
fun AlbumDetailScreen(
    albumId: String,
    modifier: Modifier = Modifier
) {
    val container = AppContainer.getInstance()
    val viewModel: AlbumDetailViewModel = viewModel(
        factory = AlbumDetailViewModelFactory(container.artistRepository)
    )

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(albumId) {
        viewModel.loadAlbumDetail(albumId)
    }

    when (val state = uiState) {
        is AlbumDetailUiState.Loading -> {
            LoadingView()
        }
        is AlbumDetailUiState.Success -> {
            AlbumDetailSuccessView(
                state = state,
                modifier = modifier
            )
        }
        is AlbumDetailUiState.Error -> {
            ErrorView(message = state.message)
        }
    }
}

@Composable
private fun AlbumDetailSuccessView(
    state: AlbumDetailUiState.Success,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        item {
            //album Cover
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(state.album.thumbUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = state.album.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )
        }

        item {
            //album Info
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = state.album.title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${state.album.artist} • ${state.album.year} • ${state.album.genre}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Description",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = state.album.description,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Justify
                )
            }
        }

        item {
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
        }

        item {
            Text(
                text = "Tracks",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        itemsIndexed(state.tracks) { index, track ->
            TrackItem(
                track = track,
                index = index
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AlbumDetailScreenPreview() {
    AlbumDetailScreen(albumId = "2115888")
}