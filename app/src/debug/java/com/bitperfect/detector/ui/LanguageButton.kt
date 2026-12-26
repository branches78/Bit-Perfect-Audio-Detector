package com.bitperfect.detector.ui

import android.app.LocaleManager
import android.os.LocaleList
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.bitperfect.detector.R

/** The app's languages (its res/values folders), each one by its own name. "" follows the phone's. */
private val LANGUAGES = listOf(
    "" to "System default",
    "en" to "English",
    "es" to "Español",
    "de" to "Deutsch",
    "fr-FR" to "Français",
    "it" to "Italiano",
    "pt-PT" to "Português",
    "tr" to "Türkçe",
    "ja" to "日本語",
    "ko" to "한국어",
    "hi" to "हिन्दी",
)

/**
 * Debug build only: changes the app's language without touching the phone's, to take the store
 * screenshots. Android remembers the choice and recreates the activity in the new language.
 */
@Composable
fun LanguageButton(modifier: Modifier = Modifier) {
    val localeManager = LocalContext.current.getSystemService(LocaleManager::class.java)
    var open by remember { mutableStateOf(false) }
    IconButton(onClick = { open = true }, modifier = modifier) {
        Icon(painterResource(R.drawable.ic_language), contentDescription = "Language")
    }
    if (!open) return
    val current = localeManager.applicationLocales.toLanguageTags()
    AlertDialog(
        onDismissRequest = { open = false },
        title = { Text("Language") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                for ((tag, name) in LANGUAGES) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.RadioButton) {
                                open = false
                                localeManager.applicationLocales = LocaleList.forLanguageTags(tag)
                            }
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = tag == current, onClick = null)
                        Text(name, Modifier.padding(start = 12.dp))
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { open = false }) { Text("Close") } },
    )
}
