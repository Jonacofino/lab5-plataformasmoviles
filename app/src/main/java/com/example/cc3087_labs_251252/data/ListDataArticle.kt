package com.example.cc3087_labs_251252.data
import com.example.cc3087_labs_251252.model.Articulo

object ListDataArticle {
    val articulo: List<Articulo> = listOf(
        Articulo(author = "Ana Robles", title = "Por qué su primera app se siente lenta", summary = "Tres decisiones de arranque que nadie revisa hasta que ya es tarde.", minutesLecture = 5, date = "12 dic"),
        Articulo(author = "Diego Marroquín", title = "El error de medir productividad en líneas de código", summary = "Qué pasa cuando el equipo optimiza para la métrica equivocada.", minutesLecture = 8, date = "9 dic"),
        Articulo(author = "Sofía René", title = "Leí la documentación completa para que no tengas que hacerlo", summary = "Un resumen honesto de lo que sí importa del primer capítulo.", minutesLecture = 4, date = "3 dic")
    )
}