package io.nexus.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF060B16)
private val SurfaceNexus = Color(0xFF111B2D)
private val Neon = Color(0xFF54D9F5)
private val SecondaryText = Color(0xFF93A9C3)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexusHome() }
    }
}


@Composable
private fun NexusHome() {
    var selected by remember { mutableStateOf("Network") }
    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Background) {
            Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("NEXUS", color = Neon, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    Spacer(Modifier.width(10.dp))
                    Text("PEER NETWORK", color = SecondaryText, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Spacer(Modifier.height(25.dp))
                Text("Your network.", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Your keys. Your connections.", color = SecondaryText, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    PulsingNetworkBackdrop()
                    Column(horizontalAlignment = Alignment.Center) {
                        Box(Modifier.size(104.dp).background(Neon.copy(alpha = .12f), CircleShape), contentAlignment = Alignment.Center) {
                            Box(Modifier.size(72.dp).background(Neon.copy(alpha = .22f), CircleShape), contentAlignment = Alignment.Center) {
                                Text("N", color = Neon, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("YOUR IDENTITY", color = Neon, letterSpacing = 2.sp, fontSize = 10.sp)
                    }
                    NodeButton("Chats", "03", Modifier.offset(x = (-112).dp, y = (-98).dp)) { selected = "Chats" }
                    NodeButton("Contacts", "12", Modifier.offset(x = (112).dp, y = (-64).dp)) { selected = "Contacts" }
                    NodeButton("Identity", "KEY", Modifier.offset(x = (-105).dp, y = (118).dp)) { selected = "Identity" }
                    NodeButton("Network", "P2P", Modifier.offset(x = (105).dp, y = (118).dp)) { selected = "Network" }
                }
                Text("TAP A NODE", color = SecondaryText, fontSize = 10.sp, letterSpacing = 2.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(14.dp))
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceNexus), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(selected.uppercase(), color = Neon, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(Modifier.height(6.dp))
                        Text(nodeDescription(selected), color = Color.White, fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text("PROTOTYPE • NETWORK NOT CONNECTED", color = SecondaryText, fontSize = 9.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }
}


private fun nodeDescription(node: String) = when (node) {
    "Chats" -> "Conversation space. Peer messaging is planned for the next milestone."
    "Contacts" -> "Connect peers through QR-based identity exchange."
    "Identity" -> "Locally owned cryptographic identity and key management."
    else -> "Peer discovery and connection status will appear in this space."
}


@Composable
private fun NodeButton(title: String, label: String, modifier: Modifier = Modifier, onTap: () -> Unit) {
    Column(modifier.clickable(onClick = onTap).padding(4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(60.dp).background(SurfaceNexus, CircleShape), contentAlignment = Alignment.Center) {
            Text(label, color = Neon, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(5.dp))
        Text(title, color = Color.White, fontSize = 11.sp)
    }
}


@Composable
private fun PulsingNetworkBackdrop() {
    val animation = rememberInfiniteTransition(label = "networkPulse")
    val alpha by animation.animateFloat(0.12f, 0.32f, infiniteRepeatable(tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "pulse")
    Box(Modifier.size(260.dp).background(Neon.copy(alpha = alpha * .12f), CircleShape))
    Box(Modifier.size(210.dp).background(Neon.copy(alpha = alpha * .09f), CircleShape))
}
