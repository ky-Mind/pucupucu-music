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

/** Pucupucu's band at the top of a page: a dusk sky, two pixel clouds, and the pixel fence of leaves on an ink line at the bottom. */
fun Modifier.pixelBand(): Modifier = drawBehind {
    val p = 4.dp.toPx()
    val w = Waktu.now()
    val Cloud = w.cloud
    drawRect(androidx.compose.ui.graphics.Brush.verticalGradient(listOf(w.top, w.bottom)))
    fun cloud(x: Float, y: Float, w: Int) {
        drawRect(Cloud, Offset(x, y), Size(w * p, 2 * p)); drawRect(Cloud, Offset(x + 2 * p, y - 2 * p), Size((w - 4) * p, 2 * p))
    }
    cloud(size.width * .68f, 6 * p, 14); cloud(-2 * p, size.height * .42f, 7); cloud(size.width * .45f, size.height * .62f, 6)
    val b = size.height
    drawRect(LeafDark, Offset(0f, b - 2.5f * p), Size(size.width, 1.5f * p))
    var x = 0f
    while (x < size.width) { drawRect(Leaf, Offset(x, b - 3f * p), Size(p, p)); x += 6 * p }
    drawRect(androidx.compose.ui.graphics.Color(0xFF1E2023), Offset(0f, b - p), Size(size.width, p * .5f))
}
