package com.example.smarttaskmanager.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.smarttaskmanager.R
import com.example.smarttaskmanager.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen() {

    val viewModel: SettingsViewModel = hiltViewModel()

    val isDarkTheme by viewModel.darkTheme.collectAsState()
    val notificationsEnabled by viewModel.notifications.collectAsState()
    val vibrationEnabled by viewModel.vibration.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()

    val backgroundColor =
        if (isDarkTheme) Color(0xFF121212) else Color.White

    val cardColor =
        if (isDarkTheme) Color(0xFF1E1E1E) else Color(0xFFF5F5F5)

    val textColor =
        if (isDarkTheme) Color.White else Color.Black

    val secondaryTextColor =
        if (isDarkTheme) Color.LightGray else Color.Gray

    var showLanguageDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = stringResource(R.string.settings),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Appearance

        SettingsCategoryTitle(
            title = stringResource(R.string.appearance),
            textColor = textColor
        )

        SettingsSwitchItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.DarkMode,
                    contentDescription = null,
                    tint = textColor
                )
            },

            title = stringResource(R.string.dark_theme),

            subtitle = stringResource(R.string.dark_theme_subtitle),

            checked = isDarkTheme,

            onCheckedChange = {
                viewModel.setDarkTheme(it)
            },

            cardColor = cardColor,
            textColor = textColor,
            secondaryTextColor = secondaryTextColor
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Notifications

        SettingsCategoryTitle(
            title = stringResource(R.string.notifications),
            textColor = textColor
        )

        SettingsSwitchItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = textColor
                )
            },

            title = stringResource(R.string.task_notifications),

            subtitle = stringResource(R.string.notifications),

            checked = notificationsEnabled,

            onCheckedChange = {
                viewModel.setNotifications(it)
            },

            cardColor = cardColor,
            textColor = textColor,
            secondaryTextColor = secondaryTextColor
        )

        Spacer(modifier = Modifier.height(12.dp))

        SettingsSwitchItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = textColor
                )
            },

            title = stringResource(R.string.vibration),

            subtitle = stringResource(R.string.vibration),

            checked = vibrationEnabled,

            onCheckedChange = {
                viewModel.setVibration(it)
            },

            cardColor = cardColor,
            textColor = textColor,
            secondaryTextColor = secondaryTextColor
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Preferences

        SettingsCategoryTitle(
            title = stringResource(R.string.preferences),
            textColor = textColor
        )

        SettingsClickableItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = null,
                    tint = textColor
                )
            },

            title = stringResource(R.string.language),

            subtitle = when (currentLanguage) {
                "ru" -> "Русский"
                else -> "English"
            },

            cardColor = cardColor,
            textColor = textColor,
            secondaryTextColor = secondaryTextColor,

            onClick = {
                showLanguageDialog = true
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // About

        SettingsCategoryTitle(
            title = stringResource(R.string.about),
            textColor = textColor
        )

        SettingsClickableItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = textColor
                )
            },

            title = stringResource(R.string.about),

            subtitle = stringResource(R.string.app_version),

            cardColor = cardColor,
            textColor = textColor,
            secondaryTextColor = secondaryTextColor
        )

        Spacer(modifier = Modifier.height(30.dp))
    }

    if (showLanguageDialog) {

        LanguageSelectionDialog(
            currentLanguage = currentLanguage,

            onLanguageSelected = {
                viewModel.setLanguage(it)
                showLanguageDialog = false
            },

            onDismiss = {
                showLanguageDialog = false
            }
        )
    }
}

@Composable
fun LanguageSelectionDialog(
    currentLanguage: String,
    onLanguageSelected: (String) -> Unit,
    onDismiss: () -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(stringResource(R.string.select_language))
        },

        text = {

            Column {

                listOf(
                    "en" to "English",
                    "ru" to "Русский"
                ).forEach { (code, title) ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onLanguageSelected(code)
                            }
                            .padding(vertical = 12.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        RadioButton(
                            selected = currentLanguage == code,

                            onClick = {
                                onLanguageSelected(code)
                            }
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(text = title)
                    }
                }
            }
        },

        confirmButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

@Composable
fun SettingsCategoryTitle(
    title: String,
    textColor: Color
) {

    Text(
        text = title,

        fontSize = 18.sp,

        fontWeight = FontWeight.SemiBold,

        color = textColor,

        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun SettingsSwitchItem(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    cardColor: Color,
    textColor: Color,
    secondaryTextColor: Color
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(cardColor)
            .padding(16.dp),

        verticalAlignment = Alignment.CenterVertically,

        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            icon()

            Spacer(modifier = Modifier.size(16.dp))

            Column {

                Text(
                    text = title,
                    color = textColor,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = subtitle,
                    color = secondaryTextColor,
                    fontSize = 13.sp
                )
            }
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun SettingsClickableItem(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    cardColor: Color,
    textColor: Color,
    secondaryTextColor: Color,
    onClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(cardColor)
            .clickable(onClick = onClick)
            .padding(16.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        icon()

        Spacer(modifier = Modifier.size(16.dp))

        Column {

            Text(
                text = title,
                color = textColor,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = subtitle,
                color = secondaryTextColor,
                fontSize = 13.sp
            )
        }
    }
}