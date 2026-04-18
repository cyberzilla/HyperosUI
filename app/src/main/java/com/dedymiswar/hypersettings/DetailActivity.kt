package com.dedymiswar.hypersettings

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private lateinit var optionViews: List<View>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val judulMenu = intent.getStringExtra("JUDUL_MENU") ?: "WLAN"
        val tvLargeTitle = findViewById<TextView>(R.id.tv_large_title)
        val tvTopTitle = findViewById<TextView>(R.id.tv_top_title)

        tvLargeTitle.text = judulMenu
        tvTopTitle.text = judulMenu

        findViewById<ImageView>(R.id.btn_back).setOnClickListener { finish() }

        val scrollView = findViewById<ScrollView>(R.id.scroll_view_detail)
        scrollView.setOnScrollChangeListener { _, _, scrollY, _, _ ->
            val fadeOutDistance = 80f
            val fadeInDistance = 40f

            if (scrollY <= fadeOutDistance) {
                tvLargeTitle.alpha = 1f - (scrollY / fadeOutDistance)
                tvTopTitle.alpha = 0f
            } else if (scrollY > fadeOutDistance && scrollY <= (fadeOutDistance + fadeInDistance)) {
                tvLargeTitle.alpha = 0f
                val progressFadeIn = (scrollY - fadeOutDistance) / fadeInDistance
                tvTopTitle.alpha = progressFadeIn
            } else {
                tvLargeTitle.alpha = 0f
                tvTopTitle.alpha = 1f
            }
            tvLargeTitle.translationY = -(scrollY * 0.4f)
        }

        setupOptionList()
        setupSwitches()
    }

    private fun setupOptionList() {
        val opt5G = findViewById<View>(R.id.opt_5g)
        val optLTE = findViewById<View>(R.id.opt_lte)
        val opt3G = findViewById<View>(R.id.opt_3g)

        opt5G.findViewById<TextView>(R.id.text_option).text = "Prefer 5G"
        optLTE.findViewById<TextView>(R.id.text_option).text = "Prefer LTE"
        opt3G.findViewById<TextView>(R.id.text_option).text = "Prefer 3G"

        optionViews = listOf(opt5G, optLTE, opt3G)
        opt5G.setOnClickListener { setSelectedOption(opt5G) }
        optLTE.setOnClickListener { setSelectedOption(optLTE) }
        opt3G.setOnClickListener { setSelectedOption(opt3G) }

        setSelectedOption(optLTE)
    }

    private fun setupSwitches() {
        // Kotlin menjadi sangat bersih!
        // Judul dan deskripsi sudah ditangani oleh XML (app:hyperTitle).
        // Anda hanya perlu memanggilnya jika butuh mendeteksi aksi klik/toggle.
        val switchData = findViewById<HyperSwitch>(R.id.switch_mobile_data)

        switchData.setOnCheckedChangeListener { isChecked ->
            // Contoh aksi: Logika saat sakelar data seluler ditekan
            // if (isChecked) enableData() else disableData()
        }
    }

    private fun setSelectedOption(selectedView: View) {
        val activeColor = Color.parseColor("#2B75FF")
        val inactiveColor = Color.parseColor("#FFFFFF")

        for (view in optionViews) {
            val iconCheck = view.findViewById<ImageView>(R.id.icon_check)
            val textOption = view.findViewById<TextView>(R.id.text_option)

            if (view == selectedView) {
                iconCheck.visibility = View.VISIBLE
                textOption.setTextColor(activeColor)
                iconCheck.setColorFilter(activeColor)
            } else {
                iconCheck.visibility = View.INVISIBLE
                textOption.setTextColor(inactiveColor)
            }
        }
    }
}