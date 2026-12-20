package br.com.vrmanual.tornado

import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

private val PdfBg = Color(0xFF0D1115)
private val PdfPanel = Color(0xFF171F26)
private val PdfAccent = Color(0xFFE0A12B)
private val PdfMuted = Color(0xFF9AA8B3)

@Composable
fun PdfLibraryScreen() {
    val context = LocalContext.current
    val directory = remember { File(context.filesDir, "manuals").apply { mkdirs() } }
    var documents by remember { mutableStateOf(directory.listFiles()?.filter { it.isFile && it.extension.equals("pdf", true) }?.sortedBy { it.name.lowercase() } ?: emptyList()) }
    var opened by remember { mutableStateOf<File?>(null) }
    var pageIndex by remember { mutableIntStateOf(0) }
    var pageCount by remember { mutableIntStateOf(0) }
    var rendered by remember { mutableStateOf<Bitmap?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    fun refreshDocuments() {
        documents = directory.listFiles()?.filter { it.isFile && it.extension.equals("pdf", true) }?.sortedBy { it.name.lowercase() } ?: emptyList()
    }

    var loadingBundled by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            val bundledCount = withContext(Dispatchers.IO) {
                val bundled = context.assets.list("manuals").orEmpty()
                    .filter { it.lowercase().endsWith(".pdf") }
                bundled.forEach { name ->
                    val target = File(directory, name)
                    if (!target.exists() || target.length() == 0L) {
                        context.assets.open("manuals/$name").use { input ->
                            target.outputStream().use { output -> input.copyTo(output) }
                        }
                    }
                }
                bundled.size
            }
            refreshDocuments()
            error = if (bundledCount == 0 && directory.listFiles()?.none { it.isFile && it.extension.equals("pdf", true) } != false) {
                "Os manuais incorporados não foram encontrados nesta versão."
            } else null
        } catch (e: Exception) {
            error = "Falha ao preparar a biblioteca offline: " + (e.localizedMessage ?: "erro desconhecido")
        } finally {
            loadingBundled = false
        }
    }

    LaunchedEffect(opened?.absolutePath, pageIndex) {
        val file = opened
        if (file == null) {
            rendered = null
            pageCount = 0
        } else {
            try {
                val result = withContext(Dispatchers.IO) {
                    ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { descriptor ->
                        PdfRenderer(descriptor).use { renderer ->
                            val count = renderer.pageCount
                            if (count <= 0) throw IllegalStateException("O PDF não contém páginas.")
                            val index = pageIndex.coerceIn(0, count - 1)
                            renderer.openPage(index).use { page ->
                                val width = 1200
                                val height = (width.toFloat() * page.height / page.width).toInt().coerceAtLeast(1)
                                val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                                bitmap.eraseColor(AndroidColor.WHITE)
                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                Pair(count, bitmap)
                            }
                        }
                    }
                }
                pageCount = result.first
                rendered = result.second
                error = null
            } catch (e: Exception) {
                rendered = null
                error = "Não foi possível abrir esta página: " + (e.localizedMessage ?: "PDF inválido")
            }
        }
    }

    Column(Modifier.fillMaxSize().background(PdfBg).padding(16.dp)) {
        if (opened == null) {
            Text("BIBLIOTECA TÉCNICA", color = PdfAccent, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
            Text("Manuais e documentos", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
            Text("Os manuais Honda já vêm dentro do aplicativo. A biblioteca é preparada automaticamente no primeiro uso e funciona sem internet, com imagens e diagramas originais.", color = PdfMuted, fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(Modifier.height(14.dp))
            Card(colors = CardDefaults.cardColors(containerColor = PdfPanel), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Description, contentDescription = null, tint = PdfAccent)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("MANUAIS INCLUÍDOS NO APK", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text("Instalação automática • consulta 100% offline", color = PdfMuted, fontSize = 10.sp)
                    }
                }
            }
            error?.let { Text(it, color = if (it.contains("importado(s)")) PdfAccent else Color(0xFFFF8A80), fontSize = 12.sp) }
            Spacer(Modifier.height(12.dp))
            Text(if (loadingBundled) "Preparando manuais..." else documents.size.toString() + " documento(s) disponíveis", color = PdfAccent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            if (documents.isEmpty()) {
                Card(colors = CardDefaults.cardColors(containerColor = PdfPanel)) {
                    Column(Modifier.padding(16.dp)) {
                        Text(if (loadingBundled) "Carregando a biblioteca..." else "Os PDFs não foram incluídos nesta compilação.", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("A versão completa precisa conter os manuais no pacote de instalação.", color = PdfMuted, fontSize = 12.sp, lineHeight = 18.sp)
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(documents, key = { it.absolutePath }) { file ->
                        Card(onClick = { opened = file; pageIndex = 0 }, colors = CardDefaults.cardColors(containerColor = PdfPanel), shape = RoundedCornerShape(12.dp)) {
                            Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Description, contentDescription = null, tint = PdfAccent, modifier = Modifier.size(28.dp))
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(file.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text((file.length() / 1024).coerceAtLeast(1).toString() + " KB • disponível offline", color = PdfMuted, fontSize = 10.sp)
                                }
                                Text("ABRIR ›", color = PdfAccent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { opened = null; rendered = null }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = PdfAccent)
                }
                Column(Modifier.weight(1f)) {
                    Text(opened!!.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1)
                    Text(if (pageCount > 0) "Página " + (pageIndex + 1) + " de " + pageCount else "Abrindo documento…", color = PdfMuted, fontSize = 10.sp)
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = { pageIndex = (pageIndex - 1).coerceAtLeast(0) }, enabled = pageIndex > 0) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                    Text("Anterior")
                }
                OutlinedButton(onClick = { pageIndex = (pageIndex + 1).coerceAtMost((pageCount - 1).coerceAtLeast(0)) }, enabled = pageCount > 0 && pageIndex < pageCount - 1) {
                    Text("Próxima")
                    Icon(Icons.Default.ArrowForward, contentDescription = null)
                }
            }
            error?.let { Text(it, color = Color(0xFFFF8A80), fontSize = 12.sp) }
            rendered?.let { bitmap ->
                Column(Modifier.fillMaxSize().background(Color(0xFF252B30), RoundedCornerShape(8.dp)).padding(4.dp).verticalScroll(rememberScrollState())) {
                    Image(bitmap.asImageBitmap(), contentDescription = "Página " + (pageIndex + 1) + " do manual", modifier = Modifier.fillMaxWidth())
                }
            } ?: run { if (error == null) Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = PdfAccent) } }
        }
    }
}
