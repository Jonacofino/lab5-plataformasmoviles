package com.example.cc3087_labs_251252.ui.components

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
import androidx.compose.ui.unit.dp

@Composable
fun TopBar(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {

        // Fila superior
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Círculo negro con la M
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF222222)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "M",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Título
            Text(
                text = "Lecturas",
                fontWeight = FontWeight.SemiBold
            )

            // Escribir
            Text(
                text = "Escribir",
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Círculo verde
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFA5D6A7))
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Menú inferior
        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text("Para ti")
            Text("Siguiendo")
            Text("Destacados")
        }
    }
}