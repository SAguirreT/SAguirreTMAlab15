package com.tecsup.avisoscampus.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.tecsup.avisoscampus.model.Aviso
import com.tecsup.avisoscampus.model.Origen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val Context.dataStore by preferencesDataStore(name = "historial_avisos")

class AvisosRepositoryDataStore(private val context: Context) : AvisosRepository {
    private val _avisos = MutableStateFlow<List<Aviso>>(emptyList())
    override val avisos: StateFlow<List<Aviso>> = _avisos.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)
    private val AVISOS_KEY = stringPreferencesKey("avisos_json")

    init {
        scope.launch {
            try {
                val prefs = context.dataStore.data.first()
                val jsonStr = prefs[AVISOS_KEY] ?: "[]"
                val list = parseJsonToList(jsonStr)
                _avisos.value = list
            } catch (_: Exception) {}
        }
    }

    override fun registrar(titulo: String, texto: String, origen: Origen): Aviso {
        val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val id = (_avisos.value.maxOfOrNull { it.id } ?: 0) + 1
        val aviso = Aviso(id, titulo, texto, origen, hora)
        val nuevaLista = listOf(aviso) + _avisos.value
        _avisos.value = nuevaLista
        scope.launch {
            try {
                context.dataStore.edit { prefs ->
                    prefs[AVISOS_KEY] = listToJson(nuevaLista)
                }
            } catch (_: Exception) {}
        }
        return aviso
    }

    private fun parseJsonToList(jsonStr: String): List<Aviso> {
        val list = mutableListOf<Aviso>()
        try {
            val jsonArray = JSONArray(jsonStr)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val id = obj.getInt("id")
                val titulo = obj.getString("titulo")
                val texto = obj.getString("texto")
                val origen = Origen.valueOf(obj.getString("origen"))
                val hora = obj.getString("hora")
                list.add(Aviso(id, titulo, texto, origen, hora))
            }
        } catch (_: Exception) {}
        return list
    }

    private fun listToJson(list: List<Aviso>): String {
        val jsonArray = JSONArray()
        for (aviso in list) {
            val obj = JSONObject().apply {
                put("id", aviso.id)
                put("titulo", aviso.titulo)
                put("texto", aviso.texto)
                put("origen", aviso.origen.name)
                put("hora", aviso.hora)
            }
            jsonArray.put(obj)
        }
        return jsonArray.toString()
    }
}
