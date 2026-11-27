package com.tecsup.avisoscampus

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.avisoscampus.data.AvisosRepositoryDataStore
import com.tecsup.avisoscampus.notificacion.Notificador
import com.tecsup.avisoscampus.receiver.CargadorReceiver
import com.tecsup.avisoscampus.receiver.ModoAvionReceiver
import com.tecsup.avisoscampus.ui.PantallaAvisos
import com.tecsup.avisoscampus.ui.PantallaCanales
import com.tecsup.avisoscampus.ui.PantallaCargador
import com.tecsup.avisoscampus.ui.PantallaHistorial
import com.tecsup.avisoscampus.ui.PantallaInicio
import com.tecsup.avisoscampus.ui.PantallaModoAvion
import com.tecsup.avisoscampus.ui.PantallaPermisos
import com.tecsup.avisoscampus.ui.PantallaRecordatorio
import com.tecsup.avisoscampus.ui.theme.AvisosCampusTheme
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel
import com.tecsup.avisoscampus.viewmodel.AvisosViewModelFactory

class MainActivity : ComponentActivity() {
    private val repository by lazy { AvisosRepositoryDataStore(applicationContext) }
    private val viewModel: AvisosViewModel by viewModels { AvisosViewModelFactory(repository) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Notificador.crearCanal(this)
        setContent {
            AvisosCampusTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                val escuchandoAvion = viewModel.escuchandoAvion.collectAsState().value
                val escuchandoCargador = viewModel.escuchandoCargador.collectAsState().value

                LaunchedEffect(Unit) {
                    if (Notificador.tienePermiso(context)) {
                        viewModel.permisoRespondido(true)
                    }
                    viewModel.eventos.collect { aviso ->
                        val mostrado = Notificador.mostrar(context, aviso)
                        if (!mostrado) {
                            viewModel.noSePudoMostrar()
                        }
                    }
                }

                DisposableEffect(escuchandoAvion) {
                    if (escuchandoAvion) {
                        val receptor = ModoAvionReceiver { activo ->
                            viewModel.alCambiarModoAvion(activo)
                        }
                        ContextCompat.registerReceiver(
                            context,
                            receptor,
                            IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED),
                            ContextCompat.RECEIVER_NOT_EXPORTED
                        )
                        onDispose {
                            context.unregisterReceiver(receptor)
                        }
                    } else {
                        onDispose { }
                    }
                }

                DisposableEffect(escuchandoCargador) {
                    if (escuchandoCargador) {
                        val receptor = CargadorReceiver { conectado ->
                            viewModel.alCambiarCargador(conectado)
                        }
                        val filtro = IntentFilter().apply {
                            addAction(Intent.ACTION_POWER_CONNECTED)
                            addAction(Intent.ACTION_POWER_DISCONNECTED)
                        }
                        ContextCompat.registerReceiver(
                            context,
                            receptor,
                            filtro,
                            ContextCompat.RECEIVER_NOT_EXPORTED
                        )
                        onDispose {
                            context.unregisterReceiver(receptor)
                        }
                    } else {
                        onDispose { }
                    }
                }

                NavHost(navController = navController, startDestination = "inicio") {
                    composable("inicio") {
                        PantallaInicio(
                            vm = viewModel,
                            onNavigateToPermisos = { navController.navigate("permisos") },
                            onNavigateToCanales = { navController.navigate("canales") },
                            onNavigateToAvisos = { navController.navigate("avisos") },
                            onNavigateToRecordatorio = { navController.navigate("recordatorio") },
                            onNavigateToModoAvion = { navController.navigate("modo_avion") },
                            onNavigateToCargador = { navController.navigate("cargador") },
                            onNavigateToHistorial = { navController.navigate("historial") }
                        )
                    }
                    composable("permisos") {
                        PantallaPermisos(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("canales") {
                        PantallaCanales(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("avisos") {
                        PantallaAvisos(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("recordatorio") {
                        PantallaRecordatorio(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("modo_avion") {
                        PantallaModoAvion(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("cargador") {
                        PantallaCargador(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                    composable("historial") {
                        PantallaHistorial(vm = viewModel, onBackClick = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}
