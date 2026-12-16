package com.aboud.message

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF090909)
private val Panel = Color(0xFF171717)
private val Gold = Color(0xFFD6B45C)
private val White = Color(0xFFF5F2EA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AboudApp() }
    }
}

@Composable
fun AboudApp() {
    var tab by remember { mutableStateOf("المحادثات") }
    var selected by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf("") }
    val chats = listOf("أحمد", "محمد", "مجموعة الأصدقاء", "العائلة")
    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Panel, primary = Gold,
        onBackground = White, onSurface = White
    )) {
        CompositionLocalProvider(LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl) {
            Surface(Modifier.fillMaxSize(), color = Black) {
                if (selected != null) {
                    Column(Modifier.fillMaxSize().padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { selected = null }) { Icon(Icons.Default.ArrowBack, null, tint = Gold) }
                            Text(selected!!, color = White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(18.dp))
                        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                            Text("ابدأ محادثتك الآن", color = Gold)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(message, { message = it }, Modifier.weight(1f), placeholder = { Text("اكتب رسالة...") })
                            IconButton(onClick = { if (message.isNotBlank()) message = "" }) {
                                Icon(Icons.Default.Send, null, tint = Gold)
                            }
                        }
                    }
                } else {
                    Column(Modifier.fillMaxSize()) {
                        Row(Modifier.fillMaxWidth().padding(20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("ABOUD", color = Gold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text("رسالة", color = White, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
                            }
                            Icon(Icons.Default.Chat, null, tint = Gold, modifier = Modifier.size(34.dp))
                        }
                        Text("مرحباً بك في عبود رسالة", color = White, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp))
                        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                            listOf("المحادثات", "المجموعات", "المساعد", "حسابي").forEach {
                                Text(it, color = if (tab == it) Gold else White, modifier = Modifier.clickable { tab = it }.padding(7.dp), fontSize = 13.sp)
                            }
                        }
                        when (tab) {
                            "المحادثات", "المجموعات" -> LazyColumn {
                                items(if (tab == "المحادثات") chats.take(2) else chats.drop(2)) { name ->
                                    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 7.dp).background(Panel, RoundedCornerShape(16.dp)).clickable { selected = name }.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.AccountCircle, null, tint = Gold, modifier = Modifier.size(38.dp))
                                        Spacer(Modifier.width(12.dp))
                                        Column {
                                            Text(name, color = White, fontWeight = FontWeight.Bold)
                                            Text("اضغط لفتح المحادثة", color = Color.LightGray, fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                            "المساعد" -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("المساعد الذكي قريباً", color = Gold) }
                            else -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("حسابك في عبود رسالة", color = Gold) }
                        }
                        Spacer(Modifier.weight(1f))
                        Text("نسخة تجريبية للواجهة فقط", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(12.dp))
                    }
                }
            }
        }
    }
}
