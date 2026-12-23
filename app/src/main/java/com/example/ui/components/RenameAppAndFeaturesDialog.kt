package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.UserPreferences

@Composable
fun RenameAppAndFeaturesDialog(
    currentPrefs: UserPreferences,
    onSave: (
        appName: String,
        appSubtitle: String,
        appTagline: String,
        mockExamName: String,
        countdownName: String,
        modulesName: String,
        flashcardsName: String,
        formulasName: String,
        mnemonicsName: String
    ) -> Unit,
    onReset: () -> Unit,
    onDismiss: () -> Unit
) {
    var appName by remember { mutableStateOf(currentPrefs.customAppName) }
    var appSubtitle by remember { mutableStateOf(currentPrefs.customAppSubtitle) }
    var appTagline by remember { mutableStateOf(currentPrefs.customAppTagline) }
    var mockExamName by remember { mutableStateOf(currentPrefs.customMockExamName) }
    var countdownName by remember { mutableStateOf(currentPrefs.customCountdownName) }
    var modulesName by remember { mutableStateOf(currentPrefs.customModulesName) }
    var flashcardsName by remember { mutableStateOf(currentPrefs.customFlashcardsName) }
    var formulasName by remember { mutableStateOf(currentPrefs.customFormulasName) }
    var mnemonicsName by remember { mutableStateOf(currentPrefs.customMnemonicsName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Customize App & Feature Names",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Freely rename any section or label across the app",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "1. App Identity & Masthead",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedTextField(
                    value = appName,
                    onValueChange = { appName = it },
                    label = { Text("App Display Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_app_name")
                )
                OutlinedTextField(
                    value = appSubtitle,
                    onValueChange = { appSubtitle = it },
                    label = { Text("Author Byline / Subtitle") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_app_subtitle")
                )
                OutlinedTextField(
                    value = appTagline,
                    onValueChange = { appTagline = it },
                    label = { Text("Top Header Tagline") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_app_tagline")
                )

                Spacer(Modifier.height(4.dp))
                Text(
                    text = "2. Core Review Features",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedTextField(
                    value = mockExamName,
                    onValueChange = { mockExamName = it },
                    label = { Text("Mock Board Exam Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_mock_exam_name")
                )
                OutlinedTextField(
                    value = countdownName,
                    onValueChange = { countdownName = it },
                    label = { Text("Countdown Timer Card Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_countdown_name")
                )
                OutlinedTextField(
                    value = modulesName,
                    onValueChange = { modulesName = it },
                    label = { Text("6 Major Subjects Section Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("field_custom_modules_name")
                )

                Spacer(Modifier.height(4.dp))
                Text(
                    text = "3. Quick Study Tools",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedTextField(
                    value = flashcardsName,
                    onValueChange = { flashcardsName = it },
                    label = { Text("Flashcards Feature Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = formulasName,
                    onValueChange = { formulasName = it },
                    label = { Text("Formulas & Math Lab Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = mnemonicsName,
                    onValueChange = { mnemonicsName = it },
                    label = { Text("Mnemonics Feature Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        appName.ifBlank { "Agri Lens Review" },
                        appSubtitle.ifBlank { "By MFRC" },
                        appTagline.ifBlank { "Move, Fight, Reach, Champion" },
                        mockExamName.ifBlank { "AgLE Mock Board Exam" },
                        countdownName.ifBlank { "AgLE Examination Countdown" },
                        modulesName.ifBlank { "6 Licensure Exam Areas" },
                        flashcardsName.ifBlank { "Flashcards" },
                        formulasName.ifBlank { "Formulas & Calculators" },
                        mnemonicsName.ifBlank { "Mnemonics & Memory Aids" }
                    )
                    onDismiss()
                },
                modifier = Modifier.heightIn(min = 48.dp).testTag("save_custom_names_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Changes")
            }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {
                        onReset()
                        onDismiss()
                    },
                    modifier = Modifier.heightIn(min = 48.dp).testTag("reset_custom_names_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Filled.RestartAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Reset")
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Cancel")
                }
            }
        }
    )
}
