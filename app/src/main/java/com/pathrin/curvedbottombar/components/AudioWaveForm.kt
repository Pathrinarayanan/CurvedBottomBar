package com.pathrin.curvedbottombar.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay


@Composable
fun MusicProgressBar(modifier : Modifier,
                     progress : Float, onValueChange:(Float)->Unit){
    BoxWithConstraints(
        modifier
            .height(40.dp)
            .fillMaxWidth()
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    val width = size.width
                    val position_x = change.position.x
                    val newProgress = (position_x / width).coerceIn(0f, 1f)
                    onValueChange(newProgress)
                }
            }
    ) {
        val width = this.maxWidth

        Box(
            Modifier
                .fillMaxWidth()
                .height(6.dp)
                .align(Alignment.CenterStart)
                .background(Color.LightGray, RoundedCornerShape(20.dp))
        )

        Box(
            Modifier
                .fillMaxWidth(progress.toFloat())
                .height(6.dp)
                .align(Alignment.CenterStart)
                .background(Color.White, RoundedCornerShape(20.dp))
        )
        Box(
            Modifier
                .size(20.dp)
                .align(Alignment.CenterStart)
                .offset { IntOffset(x = (width * progress).roundToPx(), y = 0) }
                .background(color = Color.White, CircleShape)
        )
    }
}
@Composable
fun SmoothAudioWaveform(
    amplitudes: FloatArray,
    modifier: Modifier = Modifier,
    waveColor: Color = Color(0xff6DD5ED),
    lineWidth: Float = 4f,
    smoothing: Int = 4
) {
    if (amplitudes.isEmpty()) return

    // Animated amplitudes for smooth interpolation
    val animatedAmplitudes = remember { FloatArray(amplitudes.size) { 0f } }

    LaunchedEffect(amplitudes) {
        while (true) {
            for (i in amplitudes.indices) {
                animatedAmplitudes[i] = animatedAmplitudes[i] * 0.8f + amplitudes[i] * 0.2f
            }
            delay(16) // ~60fps
        }
    }

    Canvas(modifier = modifier) {
        val n = animatedAmplitudes.size
        if (n < 2) return@Canvas

        val w = size.width
        val h = size.height
        val step = w / (n - 1).coerceAtLeast(1) // safe division

        val path = Path()
        path.moveTo(0f, h / 2)

        for (i in 0 until n step smoothing.coerceAtLeast(1)) {
            val idx = i.coerceIn(0 until n)
            val x = idx * step
            val y = h / 2 - animatedAmplitudes[idx] * h / 2
            path.lineTo(x, y)
        }

        for (i in n - 1 downTo 0 step smoothing.coerceAtLeast(1)) {
            val idx = i.coerceIn(0 until n)
            val x = idx * step
            val y = h / 2 + animatedAmplitudes[idx] * h / 2
            path.lineTo(x, y)
        }

        path.close()

        drawPath(
            path = path,
            color = waveColor
        )
    }
}