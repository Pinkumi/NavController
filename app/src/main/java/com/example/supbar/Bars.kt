package com.example.supbar

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraApp(
    titulo: String,
    mostrarVolver: Boolean,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {
    TopAppBar(
        title = { Text(titulo) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFDBEBDD)),
        navigationIcon = {
            if (mostrarVolver) {
                IconButton(onClick = onVolver) {
                    Icon(painterResource(R.drawable.flecha_volver), contentDescription = "Volver")
                }
            }
        },
        actions = {
            TextButton(onClick = onAcerca) {
                Text("Acerca")
            }
        }
    )
}

@Composable
fun BottomBar(
    ruta: String?,
    onVolverAlCatalogo: () -> Unit,
    onIrAInicio: () -> Unit
) {
    NavigationBar(containerColor = Color(0xFFDBEBDD)) {
        NavigationBarItem(
            selected = ruta == Rutas.Inicio,
            onClick = onIrAInicio,
            icon = { Text("Inicio") }
        )
        NavigationBarItem(
            selected = ruta == Rutas.Catalogo || ruta == Rutas.Detalle,
            onClick = onVolverAlCatalogo,
            icon = { Text("Catálogo") }
        )
    }
}
