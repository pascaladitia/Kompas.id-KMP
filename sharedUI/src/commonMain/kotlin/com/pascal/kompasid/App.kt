package com.pascal.kompasid

import androidx.compose.runtime.Composable
import androidx.room.RoomDatabase
import com.pascal.kompasid.data.local.database.AppDatabase
import com.pascal.kompasid.ui.navigation.RouteScreen
import com.pascal.kompasid.ui.theme.AppTheme
import com.russhwolf.settings.Settings
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun App(
    onThemeChanged: @Composable (isDark: Boolean) -> Unit = {}
) = AppTheme(onThemeChanged) {
    RouteScreen()
}

expect fun createSettings(): Settings

expect fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase>
