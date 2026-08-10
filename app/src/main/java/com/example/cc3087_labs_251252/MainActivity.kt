package com.example.cc3087_labs_251252

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.cc3087_labs_251252.data.ListDataArticle
import com.example.cc3087_labs_251252.ui.screens.ArticuloScreen
import com.example.cc3087_labs_251252.ui.theme.Cc3087labs251252Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Cc3087labs251252Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    ArticuloScreen(
                        articulos = ListDataArticle.articulo,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

}
