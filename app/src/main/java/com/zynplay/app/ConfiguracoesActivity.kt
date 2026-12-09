package com.zynplay.app

import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import androidx.appcompat.app.AppCompatActivity
import com.zynplay.app.databinding.ActivityConfiguracoesBinding
import java.io.File

class ConfiguracoesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConfiguracoesBinding

    // --- CONFIGURAÇÕES DO SERVIDOR ---
    // Altere esta URL para o endereço do seu arquivo version.json na Hostinger/cPanel
    private val VERSION_JSON_URL = "https://seudominio.com/version.json"
    private val APK_DOWNLOAD_URL = "https://seudominio.com/downloads/ZynPlay.apk"

    private var downloadManager: DownloadManager? = null
    private var downloadId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfiguracoesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val versaoAtual = BuildConfig.VERSION_NAME ?: "1.0"
        binding.tvVersaoAtual.text = "v$versaoAtual"

        verificarAtualizacao()

        binding.btnAtualizar.setOnClickListener {
            baixarInstalarNovaVersao()
        }
    }

    private fun verificarAtualizacao() {
        // Em produção, aqui você faria uma requisição HTTP para o VERSION_JSON_URL
        // e compararia com BuildConfig.VERSION_NAME
        binding.tvStatusAtualizacao.text = "Sua versão está atualizada"
        binding.btnAtualizar.isEnabled = true
    }

    private fun baixarInstalarNovaVersao() {
        binding.progressDownload.visibility = android.view.View.VISIBLE
        binding.btnAtualizar.isEnabled = false
        binding.tvStatusAtualizacao.text = "Baixando atualização..."

        val request = DownloadManager.Request(Uri.parse(APK_DOWNLOAD_URL))
            .setTitle("ZynPlay")
            .setDescription("Baixando nova versão...")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalFilesDir(this, Environment.DIRECTORY_DOWNLOADS, "ZynPlayUpdate.apk")

        downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        downloadId = downloadManager!!.enqueue(request)

        registerReceiver(downloadReceiver, IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE))
    }

    private val downloadReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action == DownloadManager.ACTION_DOWNLOAD_COMPLETE) {
                val id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1)
                if (id == downloadId) {
                    binding.progressDownload.visibility = android.view.View.GONE
                    binding.tvStatusAtualizacao.text = "Download concluído. Instalando..."
                    instalarApk()
                }
            }
        }
    }

    private fun instalarApk() {
        val apkFile = File(externalFilesDirs?.getOrNull(0) ?: externalCacheDir, "Downloads/ZynPlayUpdate.apk")
        if (!apkFile.exists()) {
            binding.tvStatusAtualizacao.text = "Arquivo não encontrado"
            binding.btnAtualizar.isEnabled = true
            return
        }

        val apkUri = androidx.core.content.FileProvider.getUriForFile(
            this,
            "com.zynplay.app.provider",
            apkFile
        )

        val installIntent = Intent(Intent.ACTION_VIEW)
        installIntent.setDataAndType(apkUri, "application/vnd.android.package-archive")
        installIntent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(installIntent)
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            unregisterReceiver(downloadReceiver)
        } catch (e: Exception) {
            // já foi desregistrado
        }
    }
}