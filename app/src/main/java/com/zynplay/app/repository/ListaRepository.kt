package com.zynplay.app.repository

import android.content.Context
import com.zynplay.app.model.ListaReproducao
import kotlinx.coroutines.flow.Flow

interface ListaRepository {
    fun salvarLista(lista: ListaReproducao)
    fun obterListas(): List<ListaReproducao>
    fun removerLista(id: Int)
    fun listasFlow(): Flow<List<ListaReproducao>>
}
