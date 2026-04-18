package com.dedymiswar.hypersettings

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.widget.SwitchCompat
import androidx.constraintlayout.widget.ConstraintLayout

// Kelas ini mewarisi kemampuan ConstraintLayout
class HyperSwitch @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val tvTitle: TextView
    private val tvDesc: TextView
    private val switchToggle: SwitchCompat

    init {
        // 1. Suntikkan layout XML yang pakai tag <merge> tadi ke dalam kelas ini
        LayoutInflater.from(context).inflate(R.layout.layout_hyper_switch, this, true)

        // 2. Terapkan efek sentuhan (ripple) dan padding khas HyperOS secara otomatis
        val typedValue = android.util.TypedValue()
        context.theme.resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true)
        setBackgroundResource(typedValue.resourceId)
        isClickable = true
        isFocusable = true

        // Konversi 20dp & 18dp menjadi ukuran pixel yang akurat di layar HP
        val padX = (20 * resources.displayMetrics.density).toInt()
        val padY = (18 * resources.displayMetrics.density).toInt()
        setPadding(padX, padY, padX, padY)

        tvTitle = findViewById(R.id.text_title)
        tvDesc = findViewById(R.id.text_desc)
        switchToggle = findViewById(R.id.switch_toggle)

        // 3. Tangkap atribut yang diketik oleh Developer di XML (hyperTitle, dll)
        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.HyperSwitch, 0, 0)

            val title = typedArray.getString(R.styleable.HyperSwitch_hyperTitle)
            val desc = typedArray.getString(R.styleable.HyperSwitch_hyperDescription)
            val isChecked = typedArray.getBoolean(R.styleable.HyperSwitch_hyperChecked, false)

            if (title != null) tvTitle.text = title

            // Sembunyikan otomatis jika deskripsinya dikosongkan
            if (desc != null && desc.isNotEmpty()) {
                tvDesc.text = desc
                tvDesc.visibility = VISIBLE
            } else {
                tvDesc.visibility = GONE
            }

            switchToggle.isChecked = isChecked

            typedArray.recycle()
        }
    }

    // =========================================
    // API PUBLIK (Untuk digunakan di Activity)
    // =========================================

    // Fungsi agar mudah mendeteksi saat sakelar ditekan
    fun setOnCheckedChangeListener(listener: (Boolean) -> Unit) {
        switchToggle.setOnCheckedChangeListener { _, isChecked ->
            listener(isChecked)
        }
    }

    // Mengecek status sakelar via Kotlin
    fun isChecked(): Boolean = switchToggle.isChecked

    // Mengubah status sakelar via Kotlin
    fun setChecked(checked: Boolean) { switchToggle.isChecked = checked }
}