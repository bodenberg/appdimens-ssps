/**
 * @author Bodenberg
 * GIT: https://github.com/bodenberg/appdimens-ssps.git
 */
package com.example.app.java;

import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import com.appdimens.ssps.code.DimenSsp;
import com.appdimens.ssps.common.DpQualifier;
import com.appdimens.ssps.common.UiModeType;
import com.example.app.databinding.ActivitySspBinding;

/**
 * EN Main activity demonstrating various features of the AppDimens library in Java.
 *
 * PT Atividade principal que demonstra vários recursos da biblioteca AppDimens em Java.
 */
public class ExampleActivity extends AppCompatActivity {

    private ActivitySspBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivitySspBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        DimenSsp.warmupSspsFactors(this);

        // EN Everything below returns pixels, ready for setTextSize(COMPLEX_UNIT_PX, …)
        // PT Tudo abaixo devolve pixels, prontos para setTextSize(COMPLEX_UNIT_PX, …)

        // EN Direct resolution (Static methods for Java)
        // PT Resolução direta (Métodos estáticos para Java)
        show("Direct: ssp(16)=" + DimenSsp.ssp(this, 16) + "px, hsp(18)=" + DimenSsp.hsp(this, 18)
                + "px, wsp(18)=" + DimenSsp.wsp(this, 18) + "px");

        // EN Inverter Shortcuts
        // PT Atalhos com Inversão
        show("Inverters: sspPh(16)=" + DimenSsp.sspPh(this, 16) + "px, sspLw(16)=" + DimenSsp.sspLw(this, 16) + "px");

        // EN Without Font Scale
        // PT Sem Escala de Fonte
        show("No font scale: sem(16)=" + DimenSsp.sem(this, 16) + "px, fontScale="
                + getResources().getConfiguration().fontScale);

        // EN Aspect ratio vs base
        // PT Aspect ratio vs base
        show("Aspect ratio: ssp(32)=" + DimenSsp.ssp(this, 32) + "px, sspa(32)=" + DimenSsp.sspa(this, 32)
                + "px, hsp(22)=" + DimenSsp.hsp(this, 22) + "px, hspa(22)=" + DimenSsp.hspa(this, 22) + "px");

        // EN Facilitators (sspRotate defaults to landscape)
        // PT Facilitadores (sspRotate usa paisagem por padrão)
        show("Facilitators: sspRotate(16, 24)=" + DimenSsp.sspRotate(this, 16, 24)
                + "px, sspMode(16, 30, TV)=" + DimenSsp.sspMode(this, 16, 30, UiModeType.TELEVISION) + "px");

        // EN ScaledSp Builder (Fluent API)
        // PT Builder ScaledSp (API Fluente)
        float scaledValue = DimenSsp.scaled(10)
                .screen(UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 720, 24)
                .screen(DpQualifier.SMALL_WIDTH, 600, 18)
                .ssp(this);
        show("Builder: scaled(10)=" + scaledValue + "px");

        // EN Resource ID resolution
        // PT Resolução de ID de recurso
        show("Resource: sspRes(25)=" + getResources().getResourceEntryName(DimenSsp.sspRes(this, 25)));

        // EN Applying a size to a TextView
        // PT Aplicando um tamanho em um TextView
        binding.results.setTextSize(TypedValue.COMPLEX_UNIT_PX, DimenSsp.ssp(this, 13));
    }

    // EN Shows each result on the screen and in Logcat.
    // PT Mostra cada resultado na tela e no Logcat.
    private void show(String line) {
        Log.d("AppDimensSspJava", line);
        binding.results.append(line + "\n");
    }
}
