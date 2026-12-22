package com.mephi.burhelper.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Chooser(
    modifier: Modifier = Modifier,
    label: String,
    placeholder: String,
    selectedValue: String?,
    options: List<String> = emptyList(),
    onOptionSelect: (String) -> Unit,
    onAddClick: () -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = { isExpanded = it },
        modifier = modifier
    ) {
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
            value = selectedValue ?: placeholder,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(text = label) },
            placeholder = { Text(text = placeholder)},
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
            colors = ExposedDropdownMenuDefaults.textFieldColors()
        )

        ExposedDropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = false }
        ) {
            if (options.isEmpty()) {
                DropdownMenuItem(
                    text = { Text(text = stringResource(R.string.dropdown_empty)) },
                    onClick = {},
                    enabled = false // не кликается и выглядит приглушённо
                )
            } else {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(text = option) },
                        onClick = {
                            onOptionSelect(option)
                            isExpanded = false
                        }
                    )
                }
            }

            DropdownMenuItem(
                text = {Text(text = stringResource(R.string.add))},
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Add, contentDescription = null)
                },
                onClick = {
                    isExpanded = false
                    onAddClick()
                },
                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
            )
        }
    }
}