package io.github.mlmgames.settings.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import io.github.mlmgames.settings.core.resources.SettingsTextKeys
import io.github.mlmgames.settings.ui.LocalStringResourceProvider
import io.github.mlmgames.settings.ui.components.resolveSettingsText

@Composable
fun MultiSelectSettingDialog(
    title: String,
    values: List<String>,
    labels: List<String>,
    selected: Set<String>,
    onDismiss: () -> Unit,
    onConfirm: (Set<String>) -> Unit,
) {
    val provider = LocalStringResourceProvider.current
    var selectedValues by remember(values, selected) { mutableStateOf(selected) }
    val allSelected = values.isNotEmpty() && selectedValues.size >= values.size

    SettingsDialog(
        onDismissRequest = onDismiss,
        title = title,
        confirmButton = {
            TextButton(onClick = { onConfirm(selectedValues) }) {
                Text(provider.resolveSettingsText(SettingsTextKeys.OK, "OK"))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(provider.resolveSettingsText(SettingsTextKeys.CANCEL, "Cancel"))
            }
        },
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = allSelected,
                    role = Role.Checkbox,
                    onValueChange = { checked ->
                        selectedValues = if (checked) values.toSet() else emptySet()
                    }
                )
                .padding(vertical = 12.dp, horizontal = 16.dp)
        ) {
            Checkbox(checked = allSelected, onCheckedChange = null)
            Spacer(Modifier.width(12.dp))
            Text(
                text = provider.resolveSettingsText(SettingsTextKeys.SELECT_ALL, "Select all"),
                style = MaterialTheme.typography.bodyLarge,
            )
        }

        if (values.size > 1) {
            HorizontalDivider()
        }

        values.forEachIndexed { index, value ->
            val checked = value in selectedValues
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = checked,
                        role = Role.Checkbox,
                        onValueChange = { next ->
                            selectedValues = if (next) {
                                selectedValues + value
                            } else {
                                selectedValues - value
                            }
                        }
                    )
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                Checkbox(checked = checked, onCheckedChange = null)
                Spacer(Modifier.width(12.dp))
                Text(
                    text = labels.getOrElse(index) { value },
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}