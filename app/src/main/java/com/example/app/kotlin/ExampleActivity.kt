package com.example.app.kotlin

import android.os.Bundle
import android.util.Log
import android.util.TypedValue
import androidx.appcompat.app.AppCompatActivity
import com.appdimens.ssps.code.*
import com.appdimens.ssps.common.DpQualifier
import com.appdimens.ssps.common.UiModeType
import com.example.app.databinding.ActivitySspBinding

/**
 * @author Bodenberg
 * GIT: https://github.com/bodenberg/appdimens-ssps.git
 */
class ExampleActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySspBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySspBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DimenSsp.warmupSspsFactors(applicationContext)

        // EN Everything below returns pixels, ready for setTextSize(COMPLEX_UNIT_PX, …)
        // PT Tudo abaixo devolve pixels, prontos para setTextSize(COMPLEX_UNIT_PX, …)

        // EN Direct usage by code (Extensions)
        // PT Uso direto via código (Extensões)
        show("Direct: 16.ssp=${16.ssp(this)}px, 18.hsp=${18.hsp(this)}px, 18.wsp=${18.wsp(this)}px")

        // EN Inverter Shortcuts
        // PT Atalhos com Inversão
        show("Inverters: 16.sspPh=${16.sspPh(this)}px, 16.sspLw=${16.sspLw(this)}px")

        // EN Without Font Scale
        // PT Sem Escala de Fonte
        show("No font scale: 16.sem=${16.sem(this)}px, fontScale=${resources.configuration.fontScale}")

        // EN Aspect ratio vs base (pixels after resource + font scale; *a applies geometry multiplier)
        // PT Aspect ratio vs base (pixels após recurso + escala de fonte; *a aplica multiplicador geométrico)
        show("Aspect ratio: 32.ssp=${32.ssp(this)}px, 32.sspa=${32.sspa(this)}px, 22.hsp=${22.hsp(this)}px, 22.hspa=${22.hspa(this)}px")

        // EN Facilitators
        // PT Facilitadores
        val rotate = 16.sspRotate(this, rotationValue = 24)
        val mode = 16.sspMode(this, modeValue = 30, uiModeType = UiModeType.TELEVISION)
        show("Facilitators: sspRotate(16, 24)=${rotate}px, sspMode(16, 30, TV)=${mode}px")

        // EN ScaledSp Builder
        // PT Builder ScaledSp
        val scaledSp = DimenSsp.scaled(10)
            .screen(UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 720, 24)
            .screen(DpQualifier.SMALL_WIDTH, 600, 18)
            .ssp(this)
        show("Builder: scaled(10)=${scaledSp}px")

        // EN Resource ID resolution
        // PT Resolução de ID de recurso
        show("Resource: 25.sspRes=${resources.getResourceEntryName(25.sspRes(this))}")

        // EN Applying a size to a TextView
        // PT Aplicando um tamanho em um TextView
        binding.results.setTextSize(TypedValue.COMPLEX_UNIT_PX, 13.ssp(this))
    }

    // EN Shows each result on the screen and in Logcat.
    // PT Mostra cada resultado na tela e no Logcat.
    private fun show(line: String) {
        Log.d("AppDimensSsp", line)
        binding.results.append(line + "\n")
    }
}
