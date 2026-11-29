package com.example.supbar

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun PantallaInicio(onExplorar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Guía de Baja California",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Text(
            "Conoce algunos lugares de Baja California. Elige uno para ver dónde está y qué puedes encontrar ahí.",
            textAlign = TextAlign.Center
        )
        Button(onClick = onExplorar) {
            Text("Explorar lugares")
        }
    }
}

@Composable
fun PantallaCatalogo(onSeleccionar: (Int) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(lugares, key = { it.id }) { lugar ->
            Card(
                onClick = { onSeleccionar(lugar.id) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(lugar.nombre, style = MaterialTheme.typography.titleMedium)
                    Text(lugar.municipio)
                }
            }
        }
    }
}

@Composable
fun PantallaDetalle(lugar: Lugar?) {
    if (lugar == null) {
        Text("No se encontró este lugar en el catálogo.", modifier = Modifier.padding(16.dp))
        return
    }

    val contexto = LocalContext.current
    val imagen = remember(lugar.id, contexto) {
        contexto.resources.getIdentifier("lugar_${lugar.id}", "drawable", contexto.packageName)
    }

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(lugar.nombre, style = MaterialTheme.typography.headlineSmall)
        if (imagen != 0) {
            Image(
                painter = painterResource(imagen),
                contentDescription = lugar.nombre,
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentScale = ContentScale.Crop
            )
        } else {
            Text("Fotografía pendiente")
        }
        Text("Municipio: ${lugar.municipio}")
        Text(lugar.descripcion)
    }
}

@Composable
fun PantallaAcerca() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Guía de Baja California", style = MaterialTheme.typography.headlineSmall)
        Text("En este catalogo podras encontrar 12 lugares turisticos en baja california para visitar.")
        Text("Yael Limon")
        Text("Programación de Dispositivos Moviles")
        Text("Práctica 6")
        Text("Universidad Autónoma de Baja California")
    }
}
