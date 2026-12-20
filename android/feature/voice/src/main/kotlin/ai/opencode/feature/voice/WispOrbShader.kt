package ai.opencode.feature.voice

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.os.Build
import androidx.compose.ui.graphics.ShaderBrush

internal class WispOrbShader(fragment: String) {
    private val shader: Shader? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) RuntimeShader(fragment) else null

    val brush: ShaderBrush? = shader?.let { ShaderBrush(it) }

    fun bindCells(bitmap: Bitmap) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val runtime = shader as? RuntimeShader ?: return
            val input = BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
                .apply { filterMode = BitmapShader.FILTER_MODE_NEAREST }
            runtime.setInputBuffer("cells", input)
        }
    }

    fun setUniform(name: String, a: Float, b: Float, c: Float, d: Float) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) (shader as? RuntimeShader)?.setFloatUniform(name, a, b, c, d)
    }
}
