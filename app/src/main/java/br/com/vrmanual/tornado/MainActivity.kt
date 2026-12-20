package br.com.vrmanual.tornado

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Bg=Color(0xFF090A0C)
private val Panel=Color(0xFF191A1D)
private val Accent=Color(0xFFE50914)
private val Muted=Color(0xFFB8B8BC)
private val Green=Color(0xFFFFFFFF)

class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{VRManualApp(applicationContext)}}
}
@Composable
private fun VRManualApp(context:Context){
 val prefs=remember{context.getSharedPreferences("vr_manual",Context.MODE_PRIVATE)}
 var page by remember{mutableStateOf("home")}
 var profile by remember{mutableStateOf(prefs.getString("profile","250")?:"250")}
 var query by remember{mutableStateOf("")}
 var selected by remember{mutableStateOf<ManualModule?>(null)}
 var note by remember{mutableStateOf("")}
 var km by remember{mutableStateOf("")}
 var history by remember{mutableStateOf(prefs.getString("history","")?:"")}
 val checked=remember{mutableStateMapOf<Int,Boolean>()}
 MaterialTheme(colorScheme=darkColorScheme(primary=Accent,secondary=Green,background=Bg,surface=Panel,onPrimary=Color.Black)){
  Scaffold(containerColor=Bg,bottomBar={Surface(color=Panel){Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal=4.dp,vertical=6.dp),horizontalArrangement=Arrangement.SpaceEvenly){
   Nav("home","Início",Icons.Default.Home,page,Modifier.weight(1f)){page="home";selected=null}
   Nav("search","Buscar",Icons.Default.Search,page,Modifier.weight(1f)){page="search";selected=null}
   Nav("maintenance","Manutenção",Icons.Default.Build,page,Modifier.weight(1f)){page="maintenance";selected=null}
   Nav("history","Histórico",Icons.Default.History,page,Modifier.weight(1f)){page="history";selected=null}
   Nav("documents","PDFs",Icons.Default.Description,page,Modifier.weight(1f)){page="documents";selected=null}
  }}}){pad->Box(Modifier.fillMaxSize().padding(pad)){
   when{
    selected!=null->Detail(selected!!,profile){selected=null}
    page=="home"->Home(profile,{profile=it;prefs.edit().putString("profile",it).apply()},{selected=it},{page=it})
    page=="search"->Search(query,{query=it},profile){selected=it}
    page=="maintenance"->Maintenance(checked)
    page=="documents"->PdfLibraryScreen()
    else->History(note,{note=it},km,{km=it},history){
     val stamp=SimpleDateFormat("dd/MM/yyyy HH:mm",Locale("pt","BR")).format(Date())
     val kmText=if(km.isBlank())"KM não informado" else km+" km"
     history=stamp+" • "+kmText+" • "+note+"\n"+history
     prefs.edit().putString("history",history).apply();note=""
    }
   }
  }}
 }
}
@Composable
private fun Nav(id:String,label:String,icon:androidx.compose.ui.graphics.vector.ImageVector,current:String,modifier:Modifier=Modifier,click:()->Unit){
 val active=current==id
 Column(modifier.clickable(onClick=click).padding(vertical=5.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(2.dp)){
  Icon(icon,contentDescription=label,tint=if(active)Accent else Muted,modifier=Modifier.size(22.dp))
  Text(label,color=if(active)Accent else Muted,fontSize=9.sp,fontWeight=if(active)FontWeight.Bold else FontWeight.Normal,maxLines=1)
 }
}
@Composable
private fun Home(profile:String,onProfile:(String)->Unit,onOpen:(ManualModule)->Unit,onPage:(String)->Unit){
 LazyColumn(Modifier.fillMaxSize(),contentPadding=PaddingValues(18.dp),verticalArrangement=Arrangement.spacedBy(11.dp)){
  item{
   Text("VR MANUAL",color=Accent,fontSize=12.sp,fontWeight=FontWeight.ExtraBold,letterSpacing=2.sp)
   Text("HONDA TORNADO",color=Color.White,fontSize=28.sp,fontWeight=FontWeight.Black)
   Text("XR 250 • 2004 | MANUAL DE OFICINA",color=Muted,fontSize=11.sp)
   Card(colors=CardDefaults.cardColors(containerColor=Panel),shape=RoundedCornerShape(16.dp)){
    Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(9.dp)){
     Text("CONFIGURAÇÃO EM CONSULTA",color=Muted,fontSize=10.sp,fontWeight=FontWeight.Bold)
     Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
      Profile("XR 250 ORIGINAL",profile=="250"){onProfile("250")}
      Profile("ADAPTAÇÃO 300",profile=="300"){onProfile("300")}
     }
     Text(if(profile=="250")"Dados documentados no manual Honda." else "Ficha separada da preparação; dados não confirmados ficam sinalizados.",color=Muted,fontSize=12.sp)
    }
   }
   Row(horizontalArrangement=Arrangement.spacedBy(7.dp)){Pill("OFFLINE",Green);Pill("FONTE IDENTIFICADA",Accent)}
   Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
    Quick("Pesquisar","BUSCA",Modifier.weight(1f)){onPage("search")}
    Quick("Registrar serviço","HISTÓRICO",Modifier.weight(1f)){onPage("history")}
   }
   Text("SISTEMAS DA MOTOCICLETA",color=Muted,fontSize=11.sp,fontWeight=FontWeight.Bold)
  }
  items(ManualData.modules){ModuleRow(it){onOpen(it)}}
  item{
   Text("ATENÇÃO: o documento recebido é uma publicação Honda de 2001. Confirme a aplicação ao ano/modelo e à peça instalada. Os dados do motor 250 não devem ser usados automaticamente no conjunto 300 cc.",color=Color(0xFFE8DCC6),fontSize=11.sp,lineHeight=17.sp)
   Text(ManualData.SOURCE,color=Muted,fontSize=10.sp)
  }
 }
}
@Composable
private fun Profile(label:String,active:Boolean,click:()->Unit){
 Surface(onClick=click,color=if(active)Accent else Color(0xFF202B34),shape=RoundedCornerShape(9.dp)){
  Text(label,color=if(active)Color.White else Color.White,modifier=Modifier.padding(10.dp),fontSize=10.sp,fontWeight=FontWeight.Bold)
 }
}
@Composable
private fun Pill(label:String,color:Color){
 Surface(color=Panel,shape=RoundedCornerShape(20.dp)){Text(label,color=color,modifier=Modifier.padding(horizontal=10.dp,vertical=6.dp),fontSize=9.sp,fontWeight=FontWeight.Bold)}
}
@Composable
private fun Quick(title:String,tag:String,modifier:Modifier,click:()->Unit){
 Card(modifier.clickable(onClick=click),colors=CardDefaults.cardColors(containerColor=Panel)){
  Column(Modifier.padding(12.dp)){Text(tag,color=Accent,fontSize=9.sp,fontWeight=FontWeight.Bold);Text(title,color=Color.White,fontSize=14.sp,fontWeight=FontWeight.Bold)}
 }
}
@Composable
private fun ModuleRow(m:ManualModule,click:()->Unit){
 Card(Modifier.fillMaxWidth().clickable(onClick=click),colors=CardDefaults.cardColors(containerColor=Panel),shape=RoundedCornerShape(13.dp)){
  Row(Modifier.padding(13.dp),verticalAlignment=Alignment.CenterVertically){
   Box(Modifier.size(4.dp,39.dp).background(Accent,RoundedCornerShape(4.dp)))
   Spacer(Modifier.width(12.dp))
   Column(Modifier.weight(1f)){
    Text(m.title,color=Color.White,fontWeight=FontWeight.Bold,fontSize=14.sp)
    Text(m.description,color=Muted,fontSize=11.sp)
    Text(m.chapter+" • "+m.items.size+" dados técnicos",color=Accent,fontSize=9.sp)
   }
   Text("›",color=Accent,fontSize=24.sp)
  }
 }
}
@Composable
private fun Detail(m:ManualModule,profile:String,back:()->Unit){
 val allowed=(profile=="250"&&m.id!="conversion")||(profile=="300"&&m.id=="conversion")
 LazyColumn(Modifier.fillMaxSize(),contentPadding=PaddingValues(17.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
  item{
   Text("‹ VOLTAR",color=Accent,modifier=Modifier.clickable(onClick=back),fontSize=12.sp,fontWeight=FontWeight.Bold)
   Text(m.title.uppercase(),color=Color.White,fontSize=23.sp,fontWeight=FontWeight.Black)
   Text(m.chapter+" • "+m.description,color=Muted,fontSize=12.sp)
   Pill(if(m.id=="conversion")"DADOS DO PROPRIETÁRIO / PENDENTE" else "BASE DOCUMENTAL HONDA",if(m.id=="conversion")Accent else Green)
   if(!allowed)Text("Este conteúdo pertence à outra configuração. Altere a seleção na tela inicial para evitar mistura de especificações.",color=Muted,fontSize=12.sp)
  }
  if(allowed)items(m.items){Tech(it)}
  if(allowed)items(m.procedures){Card(colors=CardDefaults.cardColors(containerColor=Panel)){Text(it,color=Color.White,modifier=Modifier.padding(13.dp),fontSize=12.sp,lineHeight=18.sp)}}
  item{
   HorizontalDivider(color=Panel)
   Text("FONTE E CONFIABILIDADE",color=Accent,fontWeight=FontWeight.Bold,fontSize=11.sp)
   Text(if(m.id=="conversion")"Relatos do proprietário. Fabricante, códigos e medições aguardam confirmação." else ManualData.SOURCE,color=Muted,fontSize=11.sp)
   Text("Ficha de consulta; não substitui o procedimento integral nem a conferência da peça instalada.",color=Muted,fontSize=11.sp)
  }
 }
}
@Composable
private fun Tech(item:TechItem){
 Card(colors=CardDefaults.cardColors(containerColor=Panel),shape=RoundedCornerShape(11.dp)){
  Column(Modifier.padding(13.dp),verticalArrangement=Arrangement.spacedBy(4.dp)){
   Text(item.title,color=Muted,fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(item.value,color=Color.White,fontSize=17.sp,fontWeight=FontWeight.Bold)
   Text(item.source,color=Green,fontSize=10.sp)
   if(item.note.isNotBlank())Text(item.note,color=Muted,fontSize=10.sp,lineHeight=15.sp)
  }
 }
}
@Composable
private fun Search(query:String,onQuery:(String)->Unit,profile:String,open:(ManualModule)->Unit){
 val results=remember(query,profile){
  if(query.isBlank())emptyList() else ManualData.modules.filter{m->
   val allowed=if(profile=="300")m.id=="conversion" else m.id!="conversion"
   allowed&&(m.title.contains(query,true)||m.description.contains(query,true)||m.items.any{it.title.contains(query,true)||it.value.contains(query,true)||it.note.contains(query,true)}||m.procedures.any{it.contains(query,true)})
  }
 }
 Column(Modifier.fillMaxSize().padding(17.dp)){
  Text("PESQUISAR NO MANUAL",color=Color.White,fontSize=21.sp,fontWeight=FontWeight.Black)
  Text("Busca offline por sistemas, medidas e termos técnicos.",color=Muted,fontSize=12.sp)
  OutlinedTextField(query,onQuery,Modifier.fillMaxWidth(),placeholder={Text("Ex.: folga de válvulas, carburador...")},singleLine=true,colors=OutlinedTextFieldDefaults.colors(focusedBorderColor=Accent,cursorColor=Accent))
  if(query.isBlank())Text("Digite um termo na configuração selecionada.",color=Muted,fontSize=12.sp)
  else if(results.isEmpty())Text("Nenhum módulo encontrado.",color=Muted,fontSize=12.sp)
  LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)){items(results){ModuleRow(it){open(it)}}}
 }
}
@Composable
private fun Maintenance(checked:MutableMap<Int,Boolean>){
 LazyColumn(Modifier.fillMaxSize(),contentPadding=PaddingValues(17.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
  item{
   Text("CHECKLIST DE OFICINA",color=Color.White,fontSize=21.sp,fontWeight=FontWeight.Black)
   Text("Marque os itens conferidos. O checklist não substitui a tabela do fabricante.",color=Muted,fontSize=12.sp)
   Text(checked.count{it.value}.toString()+" de "+ManualData.maintenanceTasks.size+" itens marcados",color=Accent,fontSize=12.sp,fontWeight=FontWeight.Bold)
  }
  items(ManualData.maintenanceTasks.size){i->
   Card(colors=CardDefaults.cardColors(containerColor=Panel)){
    Row(Modifier.fillMaxWidth().clickable{checked[i]=!(checked[i]?:false)}.padding(9.dp),verticalAlignment=Alignment.CenterVertically){
     Checkbox(checked[i]?:false,{checked[i]=it},colors=CheckboxDefaults.colors(checkedColor=Green))
     Text(ManualData.maintenanceTasks[i],color=Color.White,fontSize=12.sp)
    }
   }
  }
  item{Text("Intervalos do manual Honda estão no módulo Manutenção periódica. A aplicação ao motor 300 cc precisa ser validada.",color=Muted,fontSize=11.sp)}
 }
}
@Composable
private fun History(note:String,onNote:(String)->Unit,km:String,onKm:(String)->Unit,history:String,save:()->Unit){
 Column(Modifier.fillMaxSize().padding(17.dp)){
  Text("HISTÓRICO DE MANUTENÇÃO",color=Color.White,fontSize=21.sp,fontWeight=FontWeight.Black)
  Text("Os registros ficam armazenados neste aparelho.",color=Muted,fontSize=12.sp)
  OutlinedTextField(km,onKm,Modifier.fillMaxWidth(),label={Text("Quilometragem (opcional)")},keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Number))
  OutlinedTextField(note,onNote,Modifier.fillMaxWidth(),minLines=3,label={Text("Serviço, peça, observações...")})
  Button(onClick=save,enabled=note.isNotBlank(),modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Accent,contentColor=Color.White)){Text("SALVAR REGISTRO",fontWeight=FontWeight.Bold)}
  Spacer(Modifier.height(15.dp))
  Text("REGISTROS SALVOS",color=Accent,fontSize=11.sp,fontWeight=FontWeight.Bold)
  if(history.isBlank())Text("Ainda não há manutenções registradas.",color=Muted,fontSize=12.sp)
  else LazyColumn{item{Text(history,color=Color.White,fontSize=12.sp,lineHeight=20.sp)}}
 }
}
