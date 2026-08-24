package com.example.cc3087_labs_251252.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.cc3087_labs_251252.model.Article
import com.example.cc3087_labs_251252.ui.components.ArticuloItem
import com.example.cc3087_labs_251252.ui.components.TopBar
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun ArticuloScreen(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    
    var search by remember{ mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("Para ti") }
    var shortReadsOnly by remember { mutableStateOf(false) }
    var applauseCount by remember { mutableStateOf(0) }

    val filteredArticles = articles.filter { article ->

        val matchesSearch =
            article.author.contains(search, ignoreCase = true) ||
                    article.title.contains(search, ignoreCase = true)

        val matchesTab = when (selectedTab) {
            "Para ti" -> true
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        val matchesShortReads = if (shortReadsOnly) article.readingMinutes <= 5 else true


        matchesSearch && matchesTab && matchesShortReads
    }
    ArticuloContent(
        visibleArticles = filteredArticles,
        search = search,
        onSearchChange = {search = it},
        shortReadsOnly = shortReadsOnly,
        onShortReadsOnlyChange = {shortReadsOnly = it},
        selectedTab = selectedTab,
        onTabSelected = {selectedTab = it},
        applauseCount = applauseCount,
        onApplaud = {applauseCount++},
        modifier = modifier
    )

}
@xComposable
fun ArticuloContent(
    visibleArticles: List<Article>,
    search: String,
    onSearchChange: (String) -> Unit,
    shortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
    ) {
        TopBar(
            search = search,
            onSearchChange = onSearchChange,
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
            shortReadsOnly = shortReadsOnly,
            onShortReadsOnlyChange = onShortReadsOnlyChange,
            applauseCount = applauseCount,
            onApplaud = onApplaud

        )

        visibleArticles.forEach { article ->
            ArticuloItem(
                article = article
            )
        }
    }

}
@Preview(showBackground = true)
@Composable
fun ArticuloContentConResultadosPreview() {
    val sampleArticles = listOf(
        Article(
            author = "Ana Pérez",
            title = "Kotlin para principiantes",
            excerpt = "Una guía rápida para empezar con Kotlin.",
            readingMinutes = 4,
            date = "2026-08-20",
            isAuthorFollowed = true,
            isFeatured = false
        ),
        Article(
            author = "Carlos Ruiz",
            title = "Jetpack Compose en profundidad",
            excerpt = "Cómo dominar el state hoisting.",
            readingMinutes = 8,
            date = "2026-08-18",
            isAuthorFollowed = false,
            isFeatured = true
        )
    )

    ArticuloContent(
        visibleArticles = sampleArticles,
        search = "Kotlin",
        onSearchChange = {},
        shortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}

@Preview(showBackground = true)
@Composable
fun ArticuloContentVacioPreview() {
    ArticuloContent(
        visibleArticles = emptyList(),
        search = "",
        onSearchChange = {},
        shortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 0,
        onApplaud = {}
    )
}
