package com.dedymiswar.hypersettings // (Biarkan sesuai bawaan Android Studio)

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Cari elemen menu WLAN berdasarkan ID yang kita pasang di Include
        val menuWlan = findViewById<View>(R.id.menu_wlan)

        // (Opsional) Ubah teksnya melalui Kotlin
        menuWlan.findViewById<TextView>(R.id.text_title).text = "WLAN"
        menuWlan.findViewById<TextView>(R.id.text_status).text = "Connected"

        // 2. Berikan aksi klik (Tap)
        menuWlan.setOnClickListener {
            // Intent adalah perintah untuk pindah halaman
            val intent = Intent(this, DetailActivity::class.java)
            // Bawa data judul ke halaman berikutnya
            intent.putExtra("JUDUL_MENU", "WLAN")
            startActivity(intent)
        }
    }
}