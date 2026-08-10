package com.example.cc3087_labs_251252.ui.components
import com.example.cc3087_labs_251252.model.Articulo
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cc3087_labs_251252.data.ListDataArticle



@Composable
fun ArticuloItem(
    articulo: Articulo,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        //Columna de texto
        Column(
            modifier = Modifier.weight(1f)
        ) {
            //avatar + nombre
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(Color(0xFFE8A64D))
                )
                Spacer(Modifier.width(6.dp))

                Text(
                    text = articulo.author
                )
            }

            Spacer(Modifier.height(8.dp))

            //Título
            Text(
                text = articulo.title
            )
            Spacer(Modifier.height(12.dp))

            //Resumen
            Text(
                text = articulo.summary
            )

            Spacer(Modifier.height(10.dp))

            //tiempo de lectura y fecha
            Text(
                text = "${articulo.minutesLecture} min de lectura - ${articulo.date}"
            )
        }

        Spacer(Modifier.width(15.dp))

        // el box de la derecha
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color(0xFFE8DDC7))
        )
    }
}
@Preview(showBackground = true)
@Composable
fun ArticuloItemPreview(){
    ArticuloItem(articulo = ListDataArticle.articulo[0])
}