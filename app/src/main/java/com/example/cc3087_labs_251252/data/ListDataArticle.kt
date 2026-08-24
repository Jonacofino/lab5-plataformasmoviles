package com.example.cc3087_labs_251252.data
import com.example.cc3087_labs_251252.model.Article

object ListDataArticle {
    val articles: List<Article> = listOf(
        Article(
            author = "Ana Robles",
            title = "Por qué su primera app se siente lenta",
            excerpt = "Tres decisiones de arranque que nadie revisa hasta que ya es tarde.",
            readingMinutes = 5,
            date = "12 dic",
            isAuthorFollowed = false,
            isFeatured = false
        ),
        Article(
            author = "Diego Marroquín",
            title = "El error de medir productividad en líneas de código",
            excerpt = "Qué pasa cuando el equipo optimiza para la métrica equivocada.",
            readingMinutes = 8,
            date = "9 dic",
            isAuthorFollowed = true,
            isFeatured = false
        ),
        Article(
            author = "Sofía René",
            title = "Leí la documentación completa para que no tengas que hacerlo",
            excerpt = "Un resumen honesto de lo que sí importa del primer capítulo.",
            readingMinutes = 4,
            date = "3 dic",
            isAuthorFollowed = false,
            isFeatured = true
        )
    )
}