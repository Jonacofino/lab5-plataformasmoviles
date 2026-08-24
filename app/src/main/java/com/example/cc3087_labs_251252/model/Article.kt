package com.example.cc3087_labs_251252.model
data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val readingMinutes: Int,
    val date: String,
    val isAuthorFollowed: Boolean,
    val isFeatured: Boolean
)