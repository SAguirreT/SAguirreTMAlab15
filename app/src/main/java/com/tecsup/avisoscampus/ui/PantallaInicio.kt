package com.tecsup.avisoscampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.tecsup.avisoscampus.model.PermisoUi
import com.tecsup.avisoscampus.ui.theme.LavenderSoft
import com.tecsup.avisoscampus.ui.theme.PurplePrimary
import com.tecsup.avisoscampus.ui.theme.SuccessGreen
import com.tecsup.avisoscampus.ui.theme.TextSecondary
import com.tecsup.avisoscampus.ui.theme.TextTitles
import com.tecsup.avisoscampus.ui.theme.VioletSecondary
import com.tecsup.avisoscampus.ui.theme.WarningReminder
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

data class MenuItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(
    vm: AvisosViewModel,
    onNavigateToPermisos: () -> Unit,
    onNavigateToCanales: () -> Unit,
    onNavigateToAvisos: () -> Unit,
    onNavigateToRecordatorio: () -> Unit,
    onNavigateToModoAvion: () -> Unit,
    onNavigateToCargador: () -> Unit,
    onNavigateToHistorial: () -> Unit
) {
    val permiso by vm.permiso.collectAsState()
    val faltan by vm.faltan.collectAsState()
    val escuchandoAvion by vm.escuchandoAvion.collectAsState()
    val escuchandoCargador by vm.escuchandoCargador.collectAsState()
    val avisos by vm.avisos.collectAsState()

    val items = listOf(
        MenuItem("Permisos", "Notificaciones", Icons.Default.Notifications, onNavigateToPermisos),
        MenuItem("Canales", "Sistema", Icons.Default.Settings, onNavigateToCanales),
        MenuItem("Avisos", "Inmediatos", Icons.Default.Send, onNavigateToAvisos),
        MenuItem("Recordatorio", if (faltan != null) "${faltan}s restantes" else "10 segundos", Icons.Default.Star, onNavigateToRecordatorio),
        MenuItem("Modo Avión", if (escuchandoAvion) "Activo" else "Inactivo", Icons.Default.Info, onNavigateToModoAvion),
        MenuItem("Cargador", if (escuchandoCargador) "Monitoreando" else "Detenido", Icons.Default.Refresh, onNavigateToCargador),
        MenuItem("Historial", "${avisos.size} registros", Icons.Default.Notifications, onNavigateToHistorial)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("AvisosCampus", style = MaterialTheme.typography.titleLarge)
                        Text("Tu campus, siempre conectado", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PurplePrimary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Estado del sistema superior
            val (badgeText, badgeColor) = when (permiso) {
                is PermisoUi.SinPedir -> "Permiso pendiente de solicitud" to VioletSecondary
                is PermisoUi.Concedido -> "Permiso concedido y activo" to SuccessGreen
                is PermisoUi.Denegado -> "Permiso denegado" to MaterialTheme.colorScheme.error
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LavenderSoft),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(badgeColor)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Estado Académico", style = MaterialTheme.typography.labelMedium, color = TextTitles)
                        Text(badgeText, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    }
                }
            }

            Text("Panel de Funcionalidades", style = MaterialTheme.typography.titleMedium, color = TextTitles)

            // Cuadrícula de 2 columnas
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(items) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        onClick = item.onClick
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(LavenderSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = null,
                                    tint = PurplePrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column {
                                Text(item.title, style = MaterialTheme.typography.titleSmall, color = TextTitles)
                                Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                }
            }
        }
    }
}
