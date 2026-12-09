package com.zynplay.app.model

data class ListaReproducao(
    val id: Int = 0,
    val nome: String = "",
    val tipo: String = "", // "m3u8" ou "xc_api"
    val url: String = "",
    val usuario: String = "",
    val senha: String = ""
)
