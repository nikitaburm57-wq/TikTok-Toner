
package com.tiktok.toner

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17171B)
private val Muted = Color(0xFF777780)
private val Accent = Color(0xFF8B5CF6)
private val Page = Color(0xFFF7F6FA)
private val CardColor = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TonerApp()
        }
    }
}

@Composable
fun TonerApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var compactMode by remember { mutableStateOf(false) }
    var animations by remember { mutableStateOf(true) }

    val context = LocalContext.current

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Accent,
            background = Page,
            surface = CardColor,
            onBackground = Ink,
            onSurface = Ink
        )
    ) {
        Scaffold(
            containerColor = Page,
            bottomBar = {
                NavigationBar(
                    containerColor = CardColor
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = {
                            Icon(Icons.Rounded.Home, null)
                        },
                        label = { Text("Главная") }
                    )

                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = {
                            Icon(Icons.Rounded.Tune, null)
                        },
                        label = { Text("Настройки") }
                    )
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {

                // HEADER

                Row(
                    verticalAlignment = Alignment.CenterVertically
           Text(
    "TikTok.\nВ твоём стиле.",
    color = Ink,
    fontSize = 30.sp,
    lineHeight = 35.sp,
    fontWeight = FontWeight.ExtraBold
)
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                Accent,
                                RoundedCornerShape(15.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.GraphicEq,
                            null,
                            tint = Color.White,
                            modifier = Modifier.size(27.dp)
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column {
                        Text(
                            "TikTok Toner",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Ink
                        )

                        Text(
                            "Твой центр настроек",
                            color = Muted,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(Modifier.weight(1f))

                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFEDE7FF)
                    ) {
                        Text(
                            "v1.0",
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 7.dp
                            ),
                            color = Accent,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp
                        )
                    }
                }

                if (selectedTab == 0) {

                    // MAIN SCREEN

                    Surface(
                        color = Color(0xFFEDE7FF),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                "ПЕРСОНАЛИЗАЦИЯ",
                                color = Accent,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.4.sp
                            )

                            Text(
                                "TikTok.\nВ твоём стиле.",
                                color = Ink,
                                fontSize = 30.sp,
                                lineHeight = 35.sp,
                                fontWeight = FontWeight.ExtraBold
                            )

                            Text(
                                "Управляй настройками Toner в одном месте.",
                                color = Muted,
                                fontSize = 14.sp
                            )

                            Button(
                                onClick = { selectedTab = 1 },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Accent
                                ),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Открыть настройки")
                            }
                        }
                    }

                    Text(
                        "Быстрый доступ",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    ActionCard(
                        "Открыть TikTok",
                        "Перейти в установленное приложение",
                        Icons.Rounded.PlayArrow
                    ) {
                        val launch =
                            context.packageManager
                                .getLaunchIntentForPackage(
                                    "com.zhiliaoapp.musically"
                                )
                                ?: context.packageManager
                                    .getLaunchIntentForPackage(
                                        "com.ss.android.ugc.trill"
                                    )

                        if (launch != null) {
                            context.startActivity(launch)
                        } else {
                            context.startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://www.tiktok.com/")
                                )
                            )
                        }
                    }

                    ActionCard(
                        "Внешний вид",
                        "Настройки оформления Toner",
                        Icons.Rounded.Palette
                    ) {
                        selectedTab = 1
                    }

                    Text(
                        "Информация",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Toner — отдельное приложение-компаньон. " +
                            "Оно не заменяет и не изменяет APK TikTok.",
                        color = Muted,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )

                } else {

                    // SETTINGS SCREEN

                    Text(
                        "Настройки",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Text(
                        "Настрой внешний вид Toner",
                        color = Muted
                    )

                    SettingCard(
                        "Компактный интерфейс",
                        "Уменьшенные отступы и карточки",
                        compactMode
                    ) {
                        compactMode = it
                    }

                    SettingCard(
                        "Плавные анимации",
                        "Анимация элементов интерфейса",
                        animations
                    ) {
                        animations = it
                    }

                    Surface(
                        color = CardColor,
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.LightMode,
                                null,
                                tint = Accent
                            )

                            Spacer(Modifier.width(12.dp))

                            Column {
                                Text(
                                    "Светлая тема",
                                    fontWeight = FontWeight.SemiBold
                                )

                                Text(
                                    "Активна по умолчанию",
                                    color = Muted,
                                    fontSize = 12.sp
                                )
                            }

                            Spacer(Modifier.weight(1f))

                            Icon(
                                Icons.Rounded.CheckCircle,
                                null,
                                tint = Accent
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = CardColor,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 1.dp
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(44.dp)
                    .background(
                        Color(0xFFF0EBFF),
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    null,
                    tint = Accent
                )
            }

            Spacer(Modifier.width(13.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    subtitle,
                    color = Muted,
                    fontSize = 12.sp
                )
            }

            Icon(
                Icons.Rounded.ChevronRight,
                null,
                tint = Muted
            )
        }
    }
}

@Composable
private fun SettingCard(
    title: String,
    subtitle: String,
    checked: Boolean,
    onChecked: (Boolean) -> Unit
) {
    Surface(
        color = CardColor,
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    subtitle,
                    color = Muted,
                    fontSize = 12.sp
                )
            }

            Switch(
                checked = checked,
                onCheckedChange = onChecked
            )
        }
    }
}
