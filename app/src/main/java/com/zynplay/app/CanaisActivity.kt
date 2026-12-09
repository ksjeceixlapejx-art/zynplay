package com.zynplay.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.zynplay.app.databinding.ActivityCanaisBinding

class CanaisActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCanaisBinding

    // Dados mockados para o desenvolvimento
    private val mockCanais = listOf(
        Canal(1, "Canal 1", "https://seudominio.com/streams/canal1.m3u8", "TV Ao Vivo", "Esportes"),
        Canal(2, "Canal 2", "https://seudominio.com/streams/canal2.m3u8", "TV Ao Vivo", "Notícias"),
        Canal(3, "Canal 3", "https://seudominio.com/streams/canal3.m3u8", "TV Ao Vivo", "Entretenimento"),
        Canal(4, "Canal 4", "https://seudominio.com/streams/canal4.m3u8", "TV Ao Vivo", "Anime"),
        Canal(5, "Canal 5", "https://seudominio.com/streams/canal5.m3u8", "TV Ao Vivo", "Documentários"),
        Canal(6, "Canal 6", "https://seudominio.com/streams/canal6.m3u8", "TV Ao Vivo", "Infantil")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCanaisBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = GridLayoutManager(this, 3)
        binding.recyclerView.adapter = CanalAdapter(mockCanais)
    }
}

class CanalAdapter(private val canais: List<Canal>) : androidx.recyclerview.widget.RecyclerView.Adapter<CanalAdapter.CanalViewHolder>() {

    class CanalViewHolder(view: android.view.View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(view) {
        val ivLogo: android.widget.ImageView = view.findViewById(com.zynplay.app.R.id.ivLogo)
        val tvNome: android.widget.TextView = view.findViewById(com.zynplay.app.R.id.tvNome)
        val tvGrupo: android.widget.TextView = view.findViewById(com.zynplay.app.R.id.tvGrupo)
    }

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): CanalViewHolder {
        val view = androidx.cardview.widget.CardView.inflate(
            android.view.LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CanalViewHolder(view)
    }

    override fun onBindViewHolder(holder: CanalViewHolder, position: Int) {
        val canal = canais[position]
        holder.tvNome.text = canal.nome
        holder.tvGrupo.text = canal.grupo
        // Em um app real, carregaríamos a logo real aqui
        holder.ivLogo.setImageResource(com.zynplay.app.R.drawable.ic_lista)
    }

    override fun getItemCount() = canais.size
}