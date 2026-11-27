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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.tecsup.avisoscampus.ui.theme.BlueDeep
import com.tecsup.avisoscampus.ui.theme.BlueLight
import com.tecsup.avisoscampus.ui.theme.SuccessGreen
import com.tecsup.avisoscampus.ui.theme.Turquoise
import com.tecsup.avisoscampus.ui.theme.WarningAmber
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("AvisosCampus", style = MaterialTheme.typography.titleLarge)
                        Text("Tu campus, siempre conectado", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BlueDeep,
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            val (badgeText, badgeColor) = when (permiso) {
                is PermisoUi.SinPedir -> "Permiso sin solicitar" to MaterialTheme.colorScheme.secondary
                is PermisoUi.Concedido -> "Notificaciones activas (Concedido)" to SuccessGreen
                is PermisoUi.Denegado -> "Notificaciones denegadas" to MaterialTheme.colorScheme.error
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BlueLight),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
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
                        Text("Estado del sistema", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text(badgeText, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }

            Text("Menú Principal", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp))

            MenuCard(
                title = "1. Permisos",
                subtitle = "Gestiona el permiso de notificaciones del sistema",
                icon = Icons.Default.Notifications,
                iconTint = MaterialTheme.colorScheme.primary,
                onClick = onNavigateToPermisos
            )

            MenuCard(
                title = "2. Canales",
                subtitle = "Configuración nativa de Avisos y Urgentes",
                icon = Icons.Default.Settings,
                iconTint = Turquoise,
                onClick = onNavigateToCanales
            )

            MenuCard(
                title = "3. Avisos",
                subtitle = "Genera notificaciones inmediatas",
                icon = Icons.Default.Send,
                iconTint = MaterialTheme.colorScheme.primary,
                onClick = onNavigateToAvisos
            )

            MenuCard(
                title = "4. Recordatorio",
                subtitle = if (faltan != null) "Cuenta regresiva activa: ${faltan}s" else "Contador circular animado de 10 segundos",
                icon = Icons.Default.Star,
                iconTint = WarningAmber,
                onClick = onNavigateToRecordatorio
            )

            MenuCard(
                title = "5. Modo avión",
                subtitle = if (escuchandoAvion) "Receptor activo" else "Receptor inactivo",
                icon = Icons.Default.Info,
                iconTint = Turquoise,
                onClick = onNavigateToModoAvion
            )

            MenuCard(
                title = "6. Cargador",
                subtitle = if (escuchandoCargador) "Detección de energía activa" else "Detección inactiva",
                icon = Icons.Default.Refresh,
                iconTint = SuccessGreen,
                onClick = onNavigateToCargador
            )

            MenuCard(
                title = "7. Historial",
                subtitle = "${avisos.size} registros guardados con filtros e iconos",
                icon = Icons.Default.List,
                iconTint = MaterialTheme.colorScheme.primary,
                onClick = onNavigateToHistorial
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun MenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconTint.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(2.dp))
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
