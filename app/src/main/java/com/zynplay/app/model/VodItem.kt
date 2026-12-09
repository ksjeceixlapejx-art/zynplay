package com.zynplay.app.model

data class VodItem(
    val id: Int = 0,
    val nome: String = "",
    val poster: String? = null,
    val url: String = "",
    val descricao: String = "",
    val tipo: String = "movie",
    val rating: String = "",
    val year: String = ""
)
