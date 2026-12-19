package br.com.vrmanual.tornado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101418)
private val SurfaceDark = Color(0xFF1B2229)
private val Accent = Color(0xFFE0A12B)
private val Muted = Color(0xFF9EABB7)

data class ManualModule(val title: String, val subtitle: String, val status: String = "Aguardando manuais")

private val modules = listOf(
    ManualModule("Motor", "Montagem, desmontagem, cabeçote e torques"),
    ManualModule("Câmbio e embreagem", "Engrenagens, seletor e diagnóstico"),
    ManualModule("Alimentação", "Carburador, admissão e regulagens"),
    ManualModule("Elétrica", "Chicote, ignição, carga e diagramas"),
    ManualModule("Chassi e suspensão", "Direção, rodas, rolamentos e suspensão"),
    ManualModule("Freios", "Sistema dianteiro, traseiro e manutenção"),
    ManualModule("Configuração 300 cc", "Componentes e dados específicos da adaptação")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ManualApp() }
    }
}

@Composable
fun ManualApp() {
    var selected by remember { mutableStateOf<ManualModule?>(null) }
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Background,
            surface = SurfaceDark,
            primary = Accent,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Background) {
            if (selected == null) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Text("VR MANUAL", color = Accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("HONDA TORNADO", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        Text("XR 250 • 2004 | Base original + adaptação 300 cc", color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.height(18.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            InfoChip("OFFLINE")
                            InfoChip("OFICINA")
                            InfoChip("2004")
                        }
                        Spacer(Modifier.height(20.dp))
                        Text("MÓDULOS DO MANUAL", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    items(modules) { module ->
                        ModuleCard(module) { selected = module }
                    }
                    item {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "SEGURANÇA TÉCNICA",
                            color = Accent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Text(
                            "Torques, folgas e medidas só serão publicados quando houver fonte identificada. Dados da Tornado 250 e da adaptação 300 cc ficarão separados.",
                            color = Muted,
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            } else {
                Column(Modifier.fillMaxSize().padding(20.dp)) {
                    Text("‹  VOLTAR", color = Accent, modifier = Modifier.clickable { selected = null })
                    Spacer(Modifier.height(28.dp))
                    Text(selected!!.title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text(selected!!.subtitle, color = Muted, fontSize = 14.sp)
                    Spacer(Modifier.height(24.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark)) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Conteúdo em preparação", color = Accent, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Este módulo será preenchido a partir dos manuais e documentos enviados. Cada informação terá indicação da origem: manual de fábrica, documento técnico, medição do proprietário ou dado não confirmado.",
                                color = Color.White,
                                fontSize = 14.sp,
                                lineHeight = 21.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoChip(label: String) {
    Surface(color = SurfaceDark, shape = RoundedCornerShape(20.dp)) {
        Text(label, color = Accent, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ModuleCard(module: ManualModule, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(4.dp, 42.dp).background(Accent, RoundedCornerShape(4.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(module.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(4.dp))
                Text(module.subtitle, color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(7.dp))
                Text(module.status, color = Accent, fontSize = 10.sp)
            }
            Text("›", color = Accent, fontSize = 26.sp)
        }
    }
}
