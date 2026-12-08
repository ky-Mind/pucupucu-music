package com.spotifry.music.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.composed
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.layout.findRootCoordinates
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color as C
import com.spotifry.music.ui.Icons

/** Top of a screen: bold title, optional line under it, optional back row with a trailing slot. */
@Composable
fun ScreenHeader(
    title: String, modifier: Modifier = Modifier, subtitle: String? = null,
    onBack: (() -> Unit)? = null, trailing: @Composable () -> Unit = {},
) {
    Column(modifier.fillMaxWidth().pixelBand().padding(start = 20.dp, end = 20.dp, top = if (onBack == null) 22.dp else 4.dp, bottom = 26.dp)) {
        if (onBack != null) {
            Row(Modifier.fillMaxWidth().offset(x = (-12).dp), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                IconButton(onBack, Modifier.size(48.dp)) { Icon(Icons.Back, "Back") }
                Row(Modifier.offset(x = 24.dp)) { trailing() }
            }
        }
        Text(title, style = MaterialTheme.typography.displaySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
        if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 4.dp))
    }
}

/** Bold section name, like "Recently played". */
@Composable
fun SectionTitle(label: String, modifier: Modifier = Modifier) {
    Text(label, modifier.padding(start = 20.dp, end = 20.dp, top = 28.dp, bottom = 12.dp), style = MaterialTheme.typography.headlineSmall)
}


/** Pucupucu's sky follows the local time: morning 5-10, day 10-15, afternoon 15-18, night 18-5 (style.css, data-waktu). */
private enum class Waktu(val top: C, val bottom: C, val cloud: C) {
    PAGI(C(0xFFF7DCC2), C(0xFFE3E8EC), C(0xE6FFFFFF)),
    SIANG(C(0xFFC0D8EF), C(0xFFDBE7F2), C(0xE6FFFFFF)),
    SORE(C(0xFFF3C187), C(0xFFEEBFA0), C(0xD9FFECE0)),
    MALAM(C(0xFFAEB6CE), C(0xFF9AA3C0), C(0x38C8D2EB));
    companion object {
        fun now(h: Int = java.time.LocalTime.now().hour) = when { h < 5 -> MALAM; h < 10 -> PAGI; h < 15 -> SIANG; h < 18 -> SORE; else -> MALAM }
    }
}
private val Leaf = androidx.compose.ui.graphics.Color(0xFF5C8A45)
private val LeafDark = androidx.compose.ui.graphics.Color(0xFF3D6436)

/** Pucupucu's band at the top of a page: a sky that follows the time, pixel clouds, and the pixel fence of leaves on an ink line.
 *  It always spans the whole screen width and reaches up under the status bar, whatever padding the screen gives the header. */
fun Modifier.pixelBand(): Modifier = composed {
    var left by remember { mutableFloatStateOf(0f) }
    var top by remember { mutableFloatStateOf(0f) }
    var rootW by remember { mutableFloatStateOf(0f) }
    onGloballyPositioned { c ->
        val pos = c.positionInRoot(); left = pos.x; top = pos.y.coerceAtLeast(0f)
        rootW = c.findRootCoordinates().size.width.toFloat()
    }.drawBehind {
        val p = 4.dp.toPx()
        val w = Waktu.now()
        val x0 = -left; val y0 = -top; val full = if (rootW > 0f) rootW else size.width
        val b = size.height
        drawRect(androidx.compose.ui.graphics.Brush.verticalGradient(listOf(w.top, w.bottom), startY = y0, endY = b), Offset(x0, y0), Size(full, b - y0))
        fun cloud(x: Float, y: Float, n: Int) {
            drawRect(w.cloud, Offset(x0 + x, y), Size(n * p, 2 * p)); drawRect(w.cloud, Offset(x0 + x + 2 * p, y - 2 * p), Size((n - 4) * p, 2 * p))
        }
        cloud(full * .66f, 6 * p, 14); cloud(full * .82f, b * .58f, 7)
        drawRect(LeafDark, Offset(x0, b - 2.5f * p), Size(full, 1.5f * p))
        var x = x0
        while (x < x0 + full) { drawRect(Leaf, Offset(x, b - 3f * p), Size(p, p)); x += 6 * p }
        drawRect(androidx.compose.ui.graphics.Color(0xFF1E2023), Offset(x0, b - p), Size(full, p * .5f))
    }
}
