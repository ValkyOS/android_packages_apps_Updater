// SPDX-License-Identifier: Apache-2.0
package org.lineageos.updater.deviceinfo

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.lineageos.updater.R

@Composable
internal fun valkyAccent() = if (MaterialTheme.colorScheme.surface.luminance() < 0.4f)
    Color(0xFFC3B4FF) else Color(0xFF5438A7)

@Composable
internal fun ValkyHeader(version: String, android: String, date: String, patch: String, modifier: Modifier) {
    val dark = MaterialTheme.colorScheme.surface.luminance() < 0.4f
    Column(modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp)) {
        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))) {
            Canvas(Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height
                drawRect(Brush.linearGradient(listOf(Color(0xFF251E58), Color(0xFF7860DA)),
                    start = Offset(0f, h * .25f), end = Offset(w, 0f)))
                drawRect(Brush.verticalGradient(listOf(Color.Transparent, Color(0xAA201444))))
                for (x in listOf(.61f, .68f)) {
                    val path = Path().apply {
                        moveTo((x + .05f) * w, -4f)
                        quadraticBezierTo((x - .02f) * w, h * .2f, (x + .02f) * w, h * .4f)
                        lineTo((x + .16f) * w, h + 4f)
                    }
                    drawPath(path, Color.White.copy(alpha = .15f), style = Stroke(1.dp.toPx()))
                }
            }
            Column(Modifier.padding(horizontal = 22.dp, vertical = 20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(Modifier.size(19.dp)) {
                        val w = size.width
                        val h = size.height
                        drawPath(Path().apply {
                            moveTo(0f, 0f); lineTo(w * .21f, 0f)
                            lineTo(w * .5f, h * .83f); close()
                            moveTo(w * .47f, h * .62f); lineTo(w * .82f, 0f)
                            lineTo(w, 0f); lineTo(w * .52f, h); close()
                        }, Color.White)
                    }
                    Spacer(Modifier.width(9.dp))
                    Text("ValkyOS", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
                Text(version.ifBlank { "—" }, color = Color.White, fontSize = 64.sp,
                    lineHeight = 78.sp, fontWeight = FontWeight.Bold, letterSpacing = (-3).sp,
                    modifier = Modifier.padding(vertical = 7.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CheckCircle, null, Modifier.size(15.dp), tint = Color.White)
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.v131_installed), color = Color.White, fontSize = 12.sp)
                }
            }
        }
        Text(stringResource(R.string.v131_info), color = valkyAccent(), fontWeight = FontWeight.Bold,
            fontSize = 13.sp, modifier = Modifier.padding(top = 24.dp, bottom = 10.dp))
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(if (dark) Color(0xFF1C1C24) else Color(0xFFF0EDF9))
            .padding(horizontal = 14.dp)) {
            Detail(Icons.Outlined.Smartphone, R.string.v131_os, "Android $android")
            HorizontalDivider(color = valkyAccent().copy(alpha = .12f))
            Detail(Icons.Outlined.CalendarToday, R.string.v131_date, date)
            HorizontalDivider(color = valkyAccent().copy(alpha = .12f))
            Detail(Icons.Outlined.Shield, R.string.v131_patch, patch.replaceFirstChar { it.titlecase() })
        }
    }
}

@Composable
private fun Detail(icon: ImageVector, label: Int, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(36.dp).background(valkyAccent().copy(alpha = .09f),
            RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, null, Modifier.size(17.dp), tint = valkyAccent())
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(stringResource(label), fontSize = 12.sp, color = valkyAccent(), lineHeight = 17.sp)
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface, lineHeight = 22.sp)
        }
    }
}
