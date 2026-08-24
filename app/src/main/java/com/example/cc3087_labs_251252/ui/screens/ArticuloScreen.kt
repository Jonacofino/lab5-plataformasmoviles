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


    Column(
        modifier = modifier
    ) {
        TopBar(
            search = search,
            onSearchChange = { search = it },
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it },
            shortReadsOnly = shortReadsOnly,
            onShortReadsOnlyChange = { shortReadsOnly = it },
            applauseCount = applauseCount,
            onApplaud = {
                applauseCount++
            }

        )

        filteredArticles.forEach { article ->
            ArticuloItem(
                article = article
            )
        }
    }
}
