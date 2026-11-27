package com.tecsup.avisoscampus

import com.tecsup.avisoscampus.data.AvisosRepositoryMemoria
import com.tecsup.avisoscampus.model.Origen
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class AvisosViewModelTest {

    @Test
    fun testRegistrarAvisoEnRepository() {
        val repo = AvisosRepositoryMemoria()
        val viewModel = AvisosViewModel(repo)

        repo.registrar("Tarea lista", "Tu entrega fue registrada", Origen.BOTON)

        val lista = viewModel.avisos.value
        assertEquals(1, lista.size)
        assertEquals("Tarea lista", lista[0].titulo)
        assertEquals("Tu entrega fue registrada", lista[0].texto)
        assertEquals(Origen.BOTON, lista[0].origen)
    }
}
