package com.zynplay.app.repository

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.zynplay.app.model.ListaReproducao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ListaRepositoryImpl(private val context: Context) : ListaRepository {
    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences("zynplay_prefs", Context.MODE_PRIVATE)
    }
    private val gson = Gson()
    private val chave = "listas_reproducao"

    override fun salvarLista(lista: ListaReproducao) {
        val listas = obterListas().toMutableList()
        listas.removeAll { it.id == lista.id }
        listas.add(lista)
        val json = gson.toJson(listas)
        prefs.edit().putString(chave, json).apply()
    }

    override fun obterListas(): List<ListaReproducao> {
        val json = prefs.getString(chave, null) ?: return emptyList()
        return gson.fromJson(json, object : TypeToken<List<ListaReproducao>>() {}.type) ?: emptyList()
    }

    override fun removerLista(id: Int) {
        val listas = obterListas().toMutableList()
        listas.removeAll { it.id == id }
        val json = gson.toJson(listas)
        prefs.edit().putString(chave, json).apply()
    }

    override fun listasFlow(): Flow<List<ListaReproducao>> = flow { emit(obterListas()) }
}
