package com.alad.female

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF080D18)
private val panel = Color(0xFF111D33)
private val cyan = Color(0xFF00DCEB)
private val purple = Color(0xFFB65BFF)
private val muted = Color(0xFF9AA8BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ALADApp() } }
    }
}

@Composable
private fun ALADApp() {
    var settings by remember { mutableStateOf(false) }
    var dialect by remember { mutableStateOf("الفصحى") }
    var voice by remember { mutableStateOf("Aoede") }
    var dub by remember { mutableFloatStateOf(0.20f) }
    var original by remember { mutableFloatStateOf(0.50f) }
    var apiKey by remember { mutableStateOf("") }
    var showKey by remember { mutableStateOf(false) }
    var running by remember { mutableStateOf(false) }
    Surface(color = bg) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp)) {
            if (!settings) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.weight(1f)) {
                        Text("ALAD", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                        Text("AI Live Audio Dubbing", color = cyan, fontSize = 14.sp)
                    }
                    IconButton(onClick = { settings = true }) { Icon(Icons.Default.Settings, null, tint = Color.White) }
                    IconButton(onClick = { settings = true }) { Icon(Icons.Default.Info, null, tint = cyan) }
                }
                Spacer(Modifier.height(28.dp))
                CardBox {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(if (running) "LIVE" else "IDLE", color = if (running) cyan else muted, modifier = Modifier.background(Color(0xFF253044), RoundedCornerShape(12.dp)).padding(14.dp), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.weight(1f))
                        Column(horizontalAlignment = Alignment.End) {
                            Text("System Status", color = muted)
                            Text(if (running) "Active" else "Ready / Disconnected", color = Color.White, fontSize = 17.sp)
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
                CardBox {
                    Text("Target Dubbing Language", color = muted, fontSize = 17.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Arabic", color = Color.White, fontSize = 20.sp, modifier = Modifier.fillMaxWidth().background(Color(0xFF222D43), RoundedCornerShape(14.dp)).padding(16.dp))
                    Spacer(Modifier.height(14.dp))
                    Text("Regional Accent / Dialect", color = muted)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("الفصحى", "العراقية").forEach { item ->
                            FilterChip(selected = dialect == item, onClick = { dialect = item }, label = { Text(item) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFF16465A), selectedLabelColor = cyan))
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                CardBox {
                    Text("Dual Audio Mixer", color = Color.White, fontSize = 20.sp, modifier = Modifier.align(Alignment.End))
                    Spacer(Modifier.height(12.dp))
                    Text("AI Dubbed Voice   ${(dub * 100).toInt()}%", color = cyan)
                    Slider(value = dub, onValueChange = { dub = it }, colors = SliderDefaults.colors(thumbColor = cyan, activeTrackColor = cyan))
                    Text("Original Media Audio   ${(original * 100).toInt()}%", color = purple)
                    Slider(value = original, onValueChange = { original = it }, colors = SliderDefaults.colors(thumbColor = purple, activeTrackColor = purple))
                }
                Spacer(Modifier.height(20.dp))
                Button(onClick = { running = !running }, modifier = Modifier.fillMaxWidth().height(54.dp), colors = ButtonDefaults.buttonColors(containerColor = if (running) Color(0xFF6C3144) else Color(0xFF07596A))) {
                    Text(if (running) "Stop dubbing" else "Start dubbing", fontSize = 17.sp)
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(onClick = { settings = true }, modifier = Modifier.fillMaxWidth()) { Text("Settings") }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { settings = false }) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
                    Text("Settings", color = Color.White, fontSize = 28.sp)
                }
                Spacer(Modifier.height(22.dp))
                CardBox {
                    Text("Gemini API Key", color = Color.White, fontSize = 21.sp)
                    Text("Google AI Studio Live API", color = muted)
                    OutlinedTextField(value = apiKey, onValueChange = { apiKey = it }, modifier = Modifier.fillMaxWidth(), label = { Text("API key") }, singleLine = true, visualTransformation = if (showKey) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(), trailingIcon = { TextButton(onClick = { showKey = !showKey }) { Text(if (showKey) "Hide" else "Show") } })
                    Text("A Gemini API key is required for live AI dubbing.", color = muted, fontSize = 13.sp)
                    Button(onClick = { /* Opens no external URL; user can enter their own key. */ }, modifier = Modifier.fillMaxWidth()) { Text("API key is stored only in this screen") }
                }
                Spacer(Modifier.height(18.dp))
                CardBox {
                    Text("AI Voice Persona", color = Color.White, fontSize = 21.sp)
                    Text("Female voice options only", color = muted)
                    listOf("Aoede" to "Melodic & Warm", "Kore" to "Gentle & Calm", "Leda" to "Bright & Youthful", "Zephyr" to "Bright").forEach { (name, desc) ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            RadioButton(selected = voice == name, onClick = { voice = name }, colors = RadioButtonDefaults.colors(selectedColor = purple))
                            Text("$name ($desc)", color = Color.White)
                        }
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            Text("Independent UI prototype • Live audio engine is not connected in this build", color = muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(panel, Color(0xFF0D1729))), RoundedCornerShape(26.dp)).border(1.dp, Color(0xFF17485A), RoundedCornerShape(26.dp)).padding(20.dp), content = content)
}
