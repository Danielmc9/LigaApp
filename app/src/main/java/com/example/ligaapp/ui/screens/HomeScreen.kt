package com.example.ligaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class PartidoTemp(
    val jornada: String,
    val equipos: String,
    val lugarHora: String,
    val resultado: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onLogout: () -> Unit
) {
    val listaPartidos = listOf(
        PartidoTemp("Cuartos Final", "Nacional vs. Internacional", "Atanasio Girardot - 8:00 PM", "2 - 1"),
        PartidoTemp("Cuartos Final", "Junior vs. Once Caldas", "Metropolitano Barranquilla - 6:00 PM", "0 - 0"),
        PartidoTemp("Semifinales", "Junior vs. Santa Fe", "Metropolitano Barranquilla - 7:00 PM", "Pendiente"),
        PartidoTemp("Semifinales", "Nacional vs. Tolina", "Atanasio Girardot - 9:00 PM", "Pendiente"),
        PartidoTemp("Final", "Nacional vs. Junior", "Atanasio Girardot - Sab 8:00 PM", "4 - 0")
    )


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "LigaApp ⚽",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    // Botón de cerrar sesión en la esquina superior derecha
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Cerrar sesión",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(listaPartidos) { partido ->
                PartidoCard(partido = partido)
            }
        }
    }
}


@Composable
fun PartidoCard(partido: PartidoTemp) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = partido.equipos,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = partido.jornada,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = partido.lugarHora,
                    fontSize = 14.sp
                )
                Text(
                    text = partido.resultado,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (partido.resultado == "Pendiente")
                        MaterialTheme.colorScheme.outline
                    else
                        MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}