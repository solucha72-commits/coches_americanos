package com.example.myapplication.model.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.model.Product

@Composable
fun PhotosScreen(viewModel: PhotosViewModel) {

    when (val state = viewModel.uiState) {

        UiState.Loading -> {
            Text(
                text = "Cargando imágenes...",
                modifier = Modifier.padding(16.dp)
            )
        }

        UiState.Error -> {
            Text(
                text = "Error al cargar las imágenes",
                modifier = Modifier.padding(16.dp)
            )
        }

        is UiState.Success -> {
            LazyColumn {
                items(state.products) { product ->
                    CarItem(product)
                }
            }
        }
    }
}

@Composable
fun CarItem(product: Product) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
    ){
        AsyncImage(
            model = product.thumbnail,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),


        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = product.title,
            modifier = Modifier.padding(8.dp)
        )
    }

}
