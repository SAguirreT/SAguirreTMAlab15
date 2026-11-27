package com.tecsup.avisoscampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tecsup.avisoscampus.model.Aviso

@Composable
fun HistorialAvisos(avisos: List<Aviso>) {
    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Historial", style = MaterialTheme.typography.titleMedium)
            if (avisos.isEmpty()) {
                Text(
                    "Sin avisos todavía",
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    avisos.take(20).forEach { aviso ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Text(
                                "${aviso.origen.texto} · ${aviso.hora}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(aviso.titulo, style = MaterialTheme.typography.bodyLarge)
                            Text(aviso.texto, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
