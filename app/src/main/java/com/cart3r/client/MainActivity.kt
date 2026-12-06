package com.cart3r.client

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Neon = Color(0xFFFF1744)
private val Night = Color(0xFF101014)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Neon, background = Night, surface = Color(0xFF1B1B22))) {
                var enrolled by remember { mutableStateOf(false) }
                var consent by remember { mutableStateOf(false) }
                Surface(modifier = Modifier.fillMaxSize(), color = Night) {
                    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("CART3R // CLIENT", color = Neon, fontSize = 26.sp)
                        Text("Transparent device enrollment", color = Color.White)
                        Text("This app shares only information you explicitly authorize. Enrollment and each sensitive feature require clear consent.", color = Color.LightGray)
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Checkbox(checked = consent, onCheckedChange = { consent = it })
                            Text("I understand and consent to pair this device", color = Color.White)
                        }
                        Button(onClick = { enrolled = consent }, enabled = consent, shape = RoundedCornerShape(10.dp)) {
                            Text(if (enrolled) "Enrollment demo active" else "Start demo enrollment")
                        }
                        if (enrolled) Text("Demo only: connect Firebase enrollment in the next development step.", color = Neon)
                    }
                }
            }
        }
    }
}
