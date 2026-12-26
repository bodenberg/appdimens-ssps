package com.appdimens.ssps.core

import android.content.res.Resources
import android.util.TypedValue
import androidx.annotation.DimenRes

/**
 * EN
 * The number written in the `<dimen>` for the current screen (`19.20` for `19.20sp`), without the
 * font scale. `Resources.getDimension` applies the font scale to `sp` resources, so a caller that
 * then converts from `sp` would apply it twice.
 *
 * PT
 * O número escrito no `<dimen>` para a tela atual (`19.20` para `19.20sp`), sem a escala de fonte.
 * `Resources.getDimension` aplica a escala de fonte aos recursos em `sp`, então quem depois converte
 * de `sp` a aplicaria duas vezes.
 */
internal fun Resources.sspResourceValue(@DimenRes id: Int): Float {
    val out = TypedValue()
    getValue(id, out, true)
    return TypedValue.complexToFloat(out.data)
}
