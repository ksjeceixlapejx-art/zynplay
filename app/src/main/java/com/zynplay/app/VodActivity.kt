package com.zynplay.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.zynplay.app.databinding.ActivityVodBinding

class VodActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVodBinding

    // Dados mockados para o desenvolvimento
    private val mockVods = listOf(
        VodItem(1, "Filme A", "https://seudominio.com/vod/filme-a.mp4", "Aventura", "8.5", "2024"),
        VodItem(2, "Filme B", "https://seudominio.com/vod/filme-b.mp4", "Comédia", "7.8", "2023"),
        VodItem(3, "Filme C", "https://seudominio.com/vod/filme-c.mp4", "Drama", "9.2", "2025"),
        VodItem(4, "Filme D", "https://seudominio.com/vod/filme-d.mp4", "Ação", "8.1", "2022"),
        VodItem(5, "Filme E", "https://seudominio.com/vod/filme-e.mp4", "Romance", "7.5", "2021"),
        VodItem(6, "Filme F", "https://seudominio.com/vod/filme-f.mp4", "Ficção Científica", "9.0", "2024")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = GridLayoutManager(this, 3)
        binding.recyclerView.adapter = VodAdapter(mockVods)
    }
}

class VodAdapter(private val vods: List<VodItem>) : androidx.recyclerview.widget.RecyclerView.Adapter<VodAdapter.VodViewHolder>() {

    class VodViewHolder(view: android.view.View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(view) {
        val ivThumbnail: android.widget.ImageView = view.findViewById(com.zynplay.app.R.id.ivThumbnail)
        val tvTitle: android.widget.TextView = view.findViewById(com.zynplay.app.R.id.tvTitle)
        val tvRating: android.widget.TextView = view.findViewById(com.zynplay.app.R.id.tvRating)
        val tvYear: android.widget.TextView = view.findViewById(com.zynplay.app.R.id.tvYear)
    }

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): VodViewHolder {
        val view = androidx.cardview.widget.CardView.inflate(
            android.view.LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VodViewHolder(view)
    }

    override fun onBindViewHolder(holder: VodViewHolder, position: Int) {
        val vod = vods[position]
        holder.tvTitle.text = vod.nome
        holder.tvRating.text = "${vod.rating}/10"
        holder.tvYear.text = vod.year
        // Em um app real, carregaríamos a thumbnail real aqui
        holder.ivThumbnail.setImageResource(com.zynplay.app.R.drawable.ic_lista)
    }

    override fun getItemCount() = vods.size
}