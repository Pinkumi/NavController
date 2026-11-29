package com.example.supbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppPrincipal()
        }
    }
}

@Composable
fun AppPrincipal() {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val ruta = entrada?.destination?.route

    val titulo = when (ruta) {
        Rutas.Inicio -> "Inicio"
        Rutas.Catalogo -> "Lugares"
        Rutas.Detalle -> "Detalle del lugar"
        Rutas.Acerca -> "Acerca de"
        else -> "Guía de lugares"
    }

    val mostrarVolver = navController.previousBackStackEntry != null

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BarraApp(
                titulo = titulo,
                mostrarVolver = mostrarVolver,
                onVolver = { navController.popBackStack() },
                onAcerca = {
                    navController.navigate(Rutas.Acerca) {
                        launchSingleTop = true
                    }
                }
            )
        },
        bottomBar = {
            BottomBar(
                ruta = ruta,
                onVolverAlCatalogo = {
                    if (ruta != Rutas.Catalogo && !navController.popBackStack(Rutas.Catalogo, false)) {
                        navController.navigate(Rutas.Catalogo) {
                            popUpTo(Rutas.Inicio)
                            launchSingleTop = true
                        }
                    }
                },
                onIrAInicio = { navController.popBackStack(Rutas.Inicio, false) }
            )
        }
    ) { innerPadding ->
        AppGuia(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun AppGuia(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Rutas.Inicio,
        modifier = modifier,
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() }
    ) {
        composable(Rutas.Inicio) {
            PantallaInicio(
                onExplorar = { navController.navigate(Rutas.Catalogo) { launchSingleTop = true } }
            )
        }

        composable(Rutas.Catalogo) {
            PantallaCatalogo(
                onSeleccionar = { id -> navController.navigate("detalle/$id") }
            )
        }

        composable(
            Rutas.Detalle,
            arguments = listOf(navArgument("lugarId") { type = NavType.IntType })
        ) { entrada ->
            val id = entrada.arguments?.getInt("lugarId")
            PantallaDetalle(lugares.find { it.id == id })
        }

        composable(Rutas.Acerca) {
            PantallaAcerca()
        }
    }
}
