package com.qapp.quizzine.core.shared.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.qapp.quizzine.core.shared.components.badge.AppBadge
import com.qapp.quizzine.core.shared.components.badge.BadgeVariant
import com.qapp.quizzine.core.shared.components.badge.DotBadge
import com.qapp.quizzine.core.shared.components.button.AppButton
import com.qapp.quizzine.core.shared.components.button.ButtonSize
import com.qapp.quizzine.core.shared.components.button.ButtonVariant
import com.qapp.quizzine.core.shared.components.card.AppCard
import com.qapp.quizzine.core.shared.components.card.CardVariant
import com.qapp.quizzine.core.shared.components.checkbox.AppCheckbox
import com.qapp.quizzine.core.shared.components.chip.AppChip
import com.qapp.quizzine.core.shared.components.chip.ChipVariant
import com.qapp.quizzine.core.shared.components.divider.AppDivider
import com.qapp.quizzine.core.shared.components.switch.AppSwitch
import com.qapp.quizzine.core.shared.components.text_field.AppTextField
import com.qapp.quizzine.core.shared.components.text_field.AppMultiLineTextField
import com.qapp.quizzine.core.shared.components.text_field.AppPasswordTextField
import com.qapp.quizzine.core.shared.components.text_field.TextFieldVariant
import com.qapp.quizzine.core.theme.Spacing

/**
 * Quizzine Component Showcase and Documentation
 * 
 * This file demonstrates all available design system components
 * Use this as a reference for implementing components throughout the app
 * 
 * Components included:
 * - AppButton: Multiple variants and sizes
 * - AppCard: Elevated, filled, and outlined variants
 * - AppTextField: Outlined and filled text inputs
 * - AppChip: Filter, input, and suggestion chips
 * - AppBadge: Status badges with different variants
 * - AppDivider: Horizontal and vertical dividers
 * - AppIconButton: Icon buttons with different variants
 * - AppSwitch: Toggle switch component
 * - AppCheckbox: Checkbox with tri-state support
 */

/**
 * Complete component showcase demonstrating all available components
 */
@Composable
fun ComponentShowcase() {
    val scrollState = rememberScrollState()
    val textFieldValue = remember { mutableStateOf("") }
    val checkboxState = remember { mutableStateOf(false) }
    val switchState = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Spacing.xl)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(Spacing.xl),
    ) {
        // ============ BUTTONS ============
        SectionTitle("Buttons")
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppButton(
                text = "Primary",
                onClick = {},
                variant = ButtonVariant.PRIMARY,
                size = ButtonSize.MEDIUM,
            )
            AppButton(
                text = "Secondary",
                onClick = {},
                variant = ButtonVariant.SECONDARY,
                size = ButtonSize.MEDIUM,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppButton(
                text = "Danger",
                onClick = {},
                variant = ButtonVariant.DANGER,
                size = ButtonSize.MEDIUM,
            )
            AppButton(
                text = "Success",
                onClick = {},
                variant = ButtonVariant.SUCCESS,
                size = ButtonSize.MEDIUM,
            )
        }

        // Button Sizes
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppButton(
                text = "Small",
                onClick = {},
                size = ButtonSize.SMALL,
            )
            AppButton(
                text = "Medium",
                onClick = {},
                size = ButtonSize.MEDIUM,
            )
            AppButton(
                text = "Large",
                onClick = {},
                size = ButtonSize.LARGE,
            )
        }

        // ============ CARDS ============
        SectionTitle("Cards")
        
        AppCard(
            variant = CardVariant.ELEVATED,
        ) {
            Text(
                text = "Elevated Card",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(Spacing.md),
            )
        }

        AppCard(
            variant = CardVariant.FILLED,
        ) {
            Text(
                text = "Filled Card",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(Spacing.md),
            )
        }

        AppCard(
            variant = CardVariant.OUTLINED,
        ) {
            Text(
                text = "Outlined Card",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(Spacing.md),
            )
        }

        // ============ TEXT FIELDS ============
        SectionTitle("Text Fields")
        
        AppTextField(
            value = textFieldValue.value,
            onValueChange = { textFieldValue.value = it },
            label = "Outlined Input",
            placeholder = "Type here...",
            variant = TextFieldVariant.OUTLINED,
        )

        AppTextField(
            value = textFieldValue.value,
            onValueChange = { textFieldValue.value = it },
            label = "Filled Input",
            placeholder = "Type here...",
            variant = TextFieldVariant.FILLED,
        )

        AppPasswordTextField(
            value = textFieldValue.value,
            onValueChange = { textFieldValue.value = it },
        )

        AppMultiLineTextField(
            value = textFieldValue.value,
            onValueChange = { textFieldValue.value = it },
            label = "Multi-line Input",
            placeholder = "Enter longer text...",
            maxLines = 5,
        )

        // ============ CHIPS ============
        SectionTitle("Chips")
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
        ) {
            AppChip(
                label = "Filled",
                variant = ChipVariant.FILLED,
            )
            AppChip(
                label = "Outlined",
                variant = ChipVariant.OUTLINED,
            )
            AppChip(
                label = "Elevated",
                variant = ChipVariant.ELEVATED,
            )
        }

        // ============ BADGES ============
        SectionTitle("Badges")
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppBadge("5", variant = BadgeVariant.ERROR)
            AppBadge("✓", variant = BadgeVariant.SUCCESS)
            AppBadge("!", variant = BadgeVariant.WARNING)
            AppBadge("i", variant = BadgeVariant.INFO)
            DotBadge(variant = BadgeVariant.ERROR)
        }

        // ============ DIVIDERS ============
        SectionTitle("Dividers")
        AppDivider()

        // ============ SWITCH & CHECKBOX ============
        SectionTitle("Toggle Controls")
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Switch:")
            AppSwitch(
                checked = switchState.value,
                onCheckedChange = { switchState.value = it },
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Checkbox:")
            AppCheckbox(
                checked = checkboxState.value,
                onCheckedChange = { checkboxState.value = it },
            )
        }
    }
}

/**
 * Section title helper component
 */
@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = Spacing.lg),
    )
    AppDivider()
}







