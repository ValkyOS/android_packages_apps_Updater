// SPDX-License-Identifier: Apache-2.0
package org.lineageos.updater.deviceinfo.actions

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import org.lineageos.updater.R
import org.lineageos.updater.deviceinfo.valkyAccent

@Composable
fun DeviceInfoActionButtons(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var showChanges by rememberSaveable { mutableStateOf(false) }
    Column(modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Link(Icons.Outlined.FactCheck, R.string.show_changelog) { showChanges = true }
        Link(Icons.Outlined.Feedback, R.string.report_issues) {
            val url = context.getString(R.string.report_issue_url).trimEnd('/') + "/new"
            try {
                context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
            } catch (_: android.content.ActivityNotFoundException) {
                Toast.makeText(context, url, Toast.LENGTH_LONG).show()
            }
        }
    }
    if (showChanges) {
        AlertDialog(
            onDismissRequest = { showChanges = false },
            title = { Text(stringResource(R.string.show_changelog)) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    for ((heading, notes) in listOf(
                        R.string.v147_today to R.string.v147_notes,
                        R.string.v145_today to R.string.v145_notes,
                        R.string.v144_today to R.string.v144_notes,
                        R.string.v143_today to R.string.v143_notes,
                        R.string.v142_today to R.string.v142_notes,
                        R.string.v141_today to R.string.v141_notes,
                        R.string.v140_today to R.string.v140_notes,
                        R.string.v139_today to R.string.v139_notes,
                        R.string.v138_today to R.string.v138_notes,
                        R.string.v137_today to R.string.v137_notes,
                        R.string.v136_today to R.string.v136_notes,
                        R.string.v135_today to R.string.v135_notes,
                        R.string.v134_today to R.string.v134_notes,
                        R.string.v133_today to R.string.v133_notes,
                        R.string.v132_today to R.string.v132_notes,
                        R.string.v131_today to R.string.v131_notes,
                        R.string.v131_previous to R.string.v131_previous_notes,
                        R.string.v131_connectivity to R.string.v131_connectivity_notes,
                    )) {
                        Text(stringResource(heading), fontWeight = FontWeight.Bold, color = valkyAccent())
                        Text(stringResource(notes), Modifier.padding(top = 6.dp, bottom = 18.dp))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showChanges = false }) { Text(stringResource(android.R.string.ok)) }
            },
        )
    }
}

@Composable
private fun Link(icon: ImageVector, label: Int, click: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = click)
        .heightIn(min = 50.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, Modifier.size(18.dp), tint = valkyAccent())
        Text(stringResource(label), Modifier.weight(1f).padding(horizontal = 12.dp),
            fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, Modifier.size(17.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
