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
import androidx.compose.material3.TextField
import androidx.compose.material3.Switch
import androidx.compose.foundation.clickable

@Composable
fun TopBar(
    search: String,
    onSearchChange: (String) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    shortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {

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
            Text(
                text = "Para ti",
                color = if(selectedTab == "Para ti") Color.Black else Color.Gray,
                fontWeight = if (selectedTab == "Para ti") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable{onTabSelected("Para ti")}
            )
            Text(
                text = "Siguiendo",
                color = if(selectedTab == "Siguiendo") Color.Black else Color.Gray,
                fontWeight = if (selectedTab == "Siguiendo") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable{onTabSelected("Siguiendo")}
            )
            Text(
                text = "Destacados",
                color = if(selectedTab == "Destacados") Color.Black else Color.Gray,
                fontWeight = if (selectedTab == "Destacados") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable{onTabSelected("Destacados")}
            )
        }
        Row(
            modifier = Modifier.clickable {
                onApplaud()
            },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Aplausos")
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = applauseCount.toString())
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Campo de búsqueda
        TextField(
            value = search,
            onValueChange = onSearchChange,
            label = { Text("Buscar") },
            placeholder = { Text("Buscar por título o autor") }
        )
        Switch(
            checked = shortReadsOnly,
            onCheckedChange = onShortReadsOnlyChange
        )
    }
}