package com.boxcity.app.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boxcity.app.theme.*

// ============================================================
// AppButton - Baseado no Button.tsx do redecity-partner
// Variantes: primary, secondary, outline, text
// Tamanhos: small, medium, large
// ============================================================

enum class ButtonVariant { Primary, Secondary, Outline, Text }
enum class ButtonSize { Small, Medium, Large }

@Composable
fun AppButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    size: ButtonSize = ButtonSize.Medium,
    isLoading: Boolean = false,
    enabled: Boolean = true,
    leftIcon: @Composable (() -> Unit)? = null,
    rightIcon: @Composable (() -> Unit)? = null,
) {
    val containerColor = when (variant) {
        ButtonVariant.Primary -> Primary
        ButtonVariant.Secondary -> Secondary
        ButtonVariant.Outline -> Color.Transparent
        ButtonVariant.Text -> Color.Transparent
    }
    val contentColor = when (variant) {
        ButtonVariant.Primary -> TextOnPrimary
        ButtonVariant.Secondary -> TextOnPrimary
        ButtonVariant.Outline -> Primary
        ButtonVariant.Text -> Primary
    }
    val borderModifier = if (variant == ButtonVariant.Outline) {
        Modifier.border(1.dp, Primary, RoundedCornerShape(AppRadius.md))
    } else Modifier

    val verticalPadding = when (size) {
        ButtonSize.Small -> 6.dp
        ButtonSize.Medium -> 10.dp
        ButtonSize.Large -> 14.dp
    }
    val horizontalPadding = when (size) {
        ButtonSize.Small -> 12.dp
        ButtonSize.Medium -> 16.dp
        ButtonSize.Large -> 20.dp
    }
    val fontSize = when (size) {
        ButtonSize.Small -> 12.sp
        ButtonSize.Medium -> 14.sp
        ButtonSize.Large -> 16.sp
    }

    Button(
        onClick = onClick,
        modifier = modifier.then(borderModifier),
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(AppRadius.md),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.7f),
        ),
        contentPadding = PaddingValues(horizontal = horizontalPadding, vertical = verticalPadding),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = contentColor,
                strokeWidth = 2.dp,
            )
        } else {
            if (leftIcon != null) {
                leftIcon()
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                fontSize = fontSize,
            )
            if (rightIcon != null) {
                Spacer(modifier = Modifier.width(8.dp))
                rightIcon()
            }
        }
    }
}

// ============================================================
// AppCard - Baseado no Card.tsx do redecity-partner
// ============================================================

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    elevation: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(AppRadius.md),
        color = BackgroundDefault,
        shadowElevation = elevation,
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.lg),
            content = content,
        )
    }
}

// ============================================================
// AppInput - Baseado no Input.tsx do redecity-partner
// ============================================================

@Composable
fun AppInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String = "",
    error: String? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    leftIcon: @Composable (() -> Unit)? = null,
    rightIcon: @Composable (() -> Unit)? = null,
    visualTransformation: androidx.compose.ui.text.input.VisualTransformation =
        androidx.compose.ui.text.input.VisualTransformation.None,
    keyboardOptions: androidx.compose.foundation.text.KeyboardOptions =
        androidx.compose.foundation.text.KeyboardOptions.Default,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                modifier = Modifier.padding(bottom = 6.dp),
            )
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = singleLine,
            placeholder = { Text(placeholder, color = TextDisabled) },
            leadingIcon = leftIcon,
            trailingIcon = rightIcon,
            isError = error != null,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            shape = RoundedCornerShape(AppRadius.md),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BackgroundPaper,
                unfocusedContainerColor = BackgroundPaper,
                focusedBorderColor = Primary,
                unfocusedBorderColor = Divider,
                errorBorderColor = Error,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = Primary,
            ),
        )
        if (error != null) {
            Text(
                text = error,
                color = Error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}

// ============================================================
// AppHeader - Baseado no Header.tsx do redecity-partner
// ============================================================

@Composable
fun AppHeader(
    title: String,
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true,
    onBackClick: () -> Unit = {},
    rightContent: @Composable (() -> Unit)? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = BackgroundDefault,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.lg, vertical = AppSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showBackButton) {
                    IconButton(onClick = onBackClick) {
                        Text("←", fontSize = 20.sp, color = Secondary)
                    }
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Secondary,
                )
            }
            if (rightContent != null) {
                rightContent()
            }
        }
    }
}

// ============================================================
// EmptyStateView - Baseado no EmptyState.tsx do redecity-partner
// ============================================================

@Composable
fun EmptyStateView(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    buttonText: String? = null,
    onButtonClick: () -> Unit = {},
    icon: @Composable (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(AppSpacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        if (icon != null) {
            icon()
            Spacer(modifier = Modifier.height(AppSpacing.lg))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )
        if (description != null) {
            Spacer(modifier = Modifier.height(AppSpacing.sm))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center,
            )
        }
        if (buttonText != null) {
            Spacer(modifier = Modifier.height(AppSpacing.xxl))
            AppButton(
                title = buttonText,
                onClick = onButtonClick,
                variant = ButtonVariant.Primary,
            )
        }
    }
}

// ============================================================
// SettingsItem - Item de configuração reutilizável
// ============================================================

@Composable
fun SettingsItem(
    title: String,
    description: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = AppSpacing.lg),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(IconBgBlue),
            contentAlignment = Alignment.Center,
        ) {
            icon()
        }
        Spacer(modifier = Modifier.width(AppSpacing.lg))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = Secondary,
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
            )
        }
        Text("›", fontSize = 20.sp, color = TextSecondary)
    }
    HorizontalDivider(color = Divider)
}

// ============================================================
// StatCard - Card de estatísticas do Dashboard
// ============================================================

@Composable
fun StatCard(
    value: String,
    label: String,
    icon: @Composable () -> Unit,
    iconBgColor: Color = IconBgBlue,
    modifier: Modifier = Modifier,
) {
    AppCard(modifier = modifier) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconBgColor),
                contentAlignment = Alignment.Center,
            ) {
                icon()
            }
            Spacer(modifier = Modifier.height(AppSpacing.md))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = Secondary,
            )
            Spacer(modifier = Modifier.height(AppSpacing.xs))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center,
            )
        }
    }
}
