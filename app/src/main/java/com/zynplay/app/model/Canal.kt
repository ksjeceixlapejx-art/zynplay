package com.zynplay.app.model

data class Canal(
    val id: Int = 0,
    val nome: String = "",
    val logo: String? = null,
    val url: String = "",
    val grupo: String = "",
    val tipo: String = "live"
)
