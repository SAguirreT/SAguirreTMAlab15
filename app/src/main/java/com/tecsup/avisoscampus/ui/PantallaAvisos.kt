package com.tecsup.avisoscampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAvisos(vm: AvisosViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvisosCampus") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text("Permiso de notificaciones", modifier = Modifier.padding(16.dp))
            }
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text("Avisos", modifier = Modifier.padding(16.dp))
            }
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text("Recordatorio", modifier = Modifier.padding(16.dp))
            }
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text("Receptor de anuncios", modifier = Modifier.padding(16.dp))
            }
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text("Historial", modifier = Modifier.padding(16.dp))
            }
        }
    }
}
