package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.UserProgressState
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioCream
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioGray
import com.example.ui.theme.BioLightBlue
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen
import com.example.ui.theme.BioRed
import com.example.ui.theme.BioSoftGreenSurface
import com.example.ui.theme.BioWhite
import kotlinx.coroutines.launch

@Composable
fun BioScanDrawerScaffold(
    title: String,
    currentRoute: String,
    progressState: UserProgressState,
    showBackButton: Boolean = false,
    onBackClick: () -> Unit = {},
    snackbarHostState: SnackbarHostState,
    onNavigateHome: () -> Unit,
    onNavigateMaterial: (Int) -> Unit,
    onNavigateMission: () -> Unit,
    onNavigateProgress: () -> Unit,
    onLogout: () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = BioWhite,
                modifier = Modifier.width(300.dp)
            ) {
                // Drawer Brand Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(BioLogoGreen, BioDarkGreen)
                            )
                        )
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        BioScanLogoBadge(size = 54.dp)
                        Column {
                            Text(
                                text = "BIOSCAN",
                                style = MaterialTheme.typography.headlineSmall,
                                color = BioWhite,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = progressState.username.ifBlank { "Siswa Kelas VII" },
                                style = MaterialTheme.typography.bodyMedium,
                                color = BioLightBlue,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                color = BioBrightGreen.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "Progres ${progressState.overallCompletionPercent}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BioBrightGreen,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    DrawerNavRow(
                        label = "Beranda",
                        icon = Icons.Filled.Home,
                        selected = currentRoute == "home",
                        testTag = "drawer_home",
                        onClick = {
                            scope.launch { drawerState.close() }
                            onNavigateHome()
                        }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = BioLightGreen.copy(alpha = 0.25f)
                    )
                    Text(
                        text = "MODUL PEMBELAJARAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = BioGray,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)
                    )

                    (1..3).forEach { id ->
                        val unlocked = progressState.isMaterialUnlocked(id)
                        val result = progressState.quizResults[id]
                        val statusBadge = when {
                            !unlocked -> "Terkunci"
                            result?.isPassed == true -> "Tuntas (${result.score})"
                            result != null -> "Nilai ${result.score}"
                            else -> "Terbuka"
                        }
                        DrawerNavRow(
                            label = "Materi $id",
                            icon = if (unlocked) Icons.Filled.MenuBook else Icons.Filled.Lock,
                            selected = currentRoute == "material_$id",
                            enabled = true,
                            isLocked = !unlocked,
                            isPassed = result?.isPassed == true,
                            isIncomplete = result != null && !result.isPassed,
                            badgeText = statusBadge,
                            testTag = "drawer_material_$id",
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavigateMaterial(id)
                            }
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = BioLightGreen.copy(alpha = 0.25f)
                    )

                    DrawerNavRow(
                        label = "Mission BioScan",
                        icon = Icons.Filled.Biotech,
                        selected = currentRoute == "mission",
                        badgeText = "${progressState.completedMissionCount}/5",
                        testTag = "drawer_mission",
                        onClick = {
                            scope.launch { drawerState.close() }
                            onNavigateMission()
                        }
                    )

                    DrawerNavRow(
                        label = "Progres Belajar",
                        icon = Icons.Filled.BarChart,
                        selected = currentRoute == "progress",
                        badgeText = "${progressState.overallCompletionPercent}%",
                        testTag = "drawer_progress",
                        onClick = {
                            scope.launch { drawerState.close() }
                            onNavigateProgress()
                        }
                    )

                    Spacer(modifier = Modifier.weight(1f))
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = BioLightGreen.copy(alpha = 0.25f)
                    )

                    NavigationDrawerItem(
                        label = {
                            Text(
                                text = "Keluar",
                                style = MaterialTheme.typography.labelLarge,
                                color = BioRed
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                                contentDescription = "Keluar akun",
                                tint = BioRed
                            )
                        },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onLogout()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("drawer_logout"),
                        colors = NavigationDrawerItemDefaults.colors(
                            unselectedContainerColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) {
        Scaffold(
            containerColor = BioCream,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = WindowInsets.navigationBars,
            topBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(BioLogoGreen, BioDarkGreen)
                            )
                        )
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(horizontal = 8.dp, vertical = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { scope.launch { drawerState.open() } },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("hamburger_menu_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "Buka menu navigasi",
                                tint = BioWhite
                            )
                        }

                        if (showBackButton) {
                            IconButton(
                                onClick = onBackClick,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("header_back_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Kembali",
                                    tint = BioWhite
                                )
                            }
                        }

                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            color = BioWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 6.dp)
                        )

                        Box(
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clip(CircleShape)
                                .background(BioWhite.copy(alpha = 0.16f))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "IPA VII",
                                style = MaterialTheme.typography.labelSmall,
                                color = BioLightBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            },
            content = content
        )
    }
}

@Composable
private fun DrawerNavRow(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    enabled: Boolean = true,
    isLocked: Boolean = false,
    isPassed: Boolean = false,
    isIncomplete: Boolean = false,
    badgeText: String? = null,
    testTag: String,
    onClick: () -> Unit
) {
    val contentTint = when {
        isLocked -> BioGray
        selected -> BioLogoGreen
        else -> BioDarkGreen
    }
    NavigationDrawerItem(
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (isLocked) BioGray else MaterialTheme.colorScheme.onSurface
            )
        },
        icon = {
            Icon(
                imageVector = if (isPassed) Icons.Filled.CheckCircle else icon,
                contentDescription = label,
                tint = if (isPassed) BioLightGreen else contentTint
            )
        },
        badge = badgeText?.let { text ->
            {
                val bg = when {
                    isLocked -> BioGray.copy(alpha = 0.16f)
                    isPassed -> BioLightGreen.copy(alpha = 0.22f)
                    isIncomplete -> BioRed.copy(alpha = 0.16f)
                    else -> BioSoftGreenSurface
                }
                val fg = when {
                    isLocked -> BioGray
                    isPassed -> BioLogoGreen
                    isIncomplete -> BioRed
                    else -> BioDarkGreen
                }
                Surface(
                    color = bg,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.labelSmall,
                        color = fg,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        },
        selected = selected,
        onClick = { if (enabled) onClick() },
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = BioSoftGreenSurface,
            unselectedContainerColor = Color.Transparent
        )
    )
}
