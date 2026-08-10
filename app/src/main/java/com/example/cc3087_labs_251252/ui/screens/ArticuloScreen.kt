package com.example.cc3087_labs_251252.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.cc3087_labs_251252.model.Articulo
import com.example.cc3087_labs_251252.ui.components.ArticuloItem
import com.example.cc3087_labs_251252.ui.components.TopBar

@Composable
fun ArticuloScreen(
    articulos: List<Articulo>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        TopBar()
        articulos.forEach { articulo ->
            ArticuloItem(
                articulo = articulo
            )
        }
    }
}
