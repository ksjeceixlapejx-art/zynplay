package com.zynplay.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.zynplay.app.databinding.ActivityListasBinding
import com.zynplay.app.model.ListaReproducao
import com.zynplay.app.repository.ListaRepositoryImpl

class ListasActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListasBinding
    private val repository by lazy { ListaRepositoryImpl(this) }
    private var tipoSelecionado = "m3u8"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tabTipo.addOnTabSelectedListener(object : com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                tipoSelecionado = if (tab?.position == 0) "m3u8" else "xc_api"
                binding.layoutM3u8.visibility = if (tipoSelecionado == "m3u8") android.view.View.VISIBLE else android.view.View.GONE
                binding.layoutXc.visibility = if (tipoSelecionado == "xc_api") android.view.View.VISIBLE else android.view.View.GONE
            }
            override fun onTabUnselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
            override fun onTabReselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
        })

        binding.btnSalvar.setOnClickListener {
            val nome = binding.etNomeLista.text.toString().ifBlank { "Lista ${System.currentTimeMillis()}" }
            val lista = if (tipoSelecionado == "m3u8") {
                ListaReproducao(
                    id = System.currentTimeMillis().toInt(),
                    nome = nome,
                    tipo = "m3u8",
                    url = binding.etM3u8Url.text.toString()
                )
            } else {
                ListaReproducao(
                    id = System.currentTimeMillis().toInt(),
                    nome = nome,
                    tipo = "xc_api",
                    url = binding.etServerUrl.text.toString(),
                    usuario = binding.etUsername.text.toString(),
                    senha = binding.etPassword.text.toString()
                )
            }
            repository.salvarLista(lista)
            finish()
        }
    }
}
