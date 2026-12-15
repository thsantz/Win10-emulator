package com.thsantz.win10emulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val WinBlue = Color(0xFF0078D4)
private val Panel = Color(0xFF20242B)
private val PanelRaised = Color(0xFF2B3038)
private val Muted = Color(0xFFB8C0CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = WinBlue,
                    background = Color(0xFF11151B),
                    surface = Panel,
                    onPrimary = Color.White,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                Win10EmulatorHome()
            }
        }
    }
}

@Composable
private fun Win10EmulatorHome() {
    var memoryGb by remember { mutableFloatStateOf(3f) }
    var cpuCores by remember { mutableFloatStateOf(2f) }
    var saved by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF11151B)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(5.dp)
                        .height(42.dp)
                        .background(WinBlue, RoundedCornerShape(4.dp))
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Win10 Emulator",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Virtualização Windows para Android",
                        color = Muted,
                        fontSize = 13.sp
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = PanelRaised),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("MÁQUINA VIRTUAL", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Windows 10", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(5.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier
                                .width(8.dp)
                                .height(8.dp)
                                .background(Color(0xFFFFB547), RoundedCornerShape(50))
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Motor QEMU ainda não instalado", color = Muted, fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Text(
                        "A interface está pronta para receber o mecanismo de virtualização. Nenhum Windows será iniciado nesta versão.",
                        color = Muted,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }

            Text("Configuração inicial", fontSize = 19.sp, fontWeight = FontWeight.SemiBold)

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Memória RAM da VM", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                        Text("${memoryGb.toInt()} GB", color = Color(0xFF75BFFF), fontWeight = FontWeight.Bold)
                    }
                    Slider(
                        value = memoryGb,
                        onValueChange = { memoryGb = it; saved = false },
                        valueRange = 2f..4f,
                        steps = 1
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Processadores virtuais", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                        Text("${cpuCores.toInt()} vCPU", color = Color(0xFF75BFFF), fontWeight = FontWeight.Bold)
                    }
                    Slider(
                        value = cpuCores,
                        onValueChange = { cpuCores = it; saved = false },
                        valueRange = 1f..4f,
                        steps = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Disco virtual máximo", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                        Text("64 GB", color = Color(0xFF75BFFF), fontWeight = FontWeight.Bold)
                    }
                    Text(
                        "Planejado como QCOW2 de alocação dinâmica: o arquivo cresce conforme o uso.",
                        color = Muted,
                        fontSize = 12.sp,
                        lineHeight = 17.sp
                    )
                    Button(
                        onClick = { saved = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (saved) "Configuração selecionada" else "Salvar configuração")
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = PanelRaised),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Próximas etapas", fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text("1. Integrar QEMU ARM64 e emulação x86-64", color = Muted, fontSize = 13.sp)
                    Text("2. Criar e gerenciar disco virtual QCOW2", color = Muted, fontSize = 13.sp)
                    Text("3. Conectar teclado, mouse, toque e áudio", color = Muted, fontSize = 13.sp)
                    Text("4. Instalar o Windows usando sua ISO", color = Muted, fontSize = 13.sp)
                }
            }

            Spacer(Modifier.weight(1f))
            Text(
                "VERSÃO 0.1.0 • REDMI PAD PRO • ARM64",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color(0xFF77818F),
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
        }
    }
}
