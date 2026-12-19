package br.com.vrmanual.tornado

data class TechItem(val title: String, val value: String, val source: String, val note: String = "")
data class ManualModule(val id: String, val title: String, val description: String, val chapter: String, val items: List<TechItem>, val procedures: List<String> = emptyList())

object ManualData {
    const val SOURCE = "Manual de Serviços Honda XR250 — Moto Honda da Amazônia Ltda., 2001"
    val modules = listOf(
        ManualModule("general","Informações gerais","Identificação, dimensões e dados básicos","Capítulo 1", listOf(
            TechItem("Cilindrada original","249,0 cm³","Manual Honda, p. 1-3","Não se aplica automaticamente ao motor convertido para 300 cc."),
            TechItem("Diâmetro × curso","73,0 × 59,5 mm","Manual Honda, p. 1-3"),
            TechItem("Taxa de compressão","9,3:1","Manual Honda, p. 1-3"),
            TechItem("Tanque de combustível","11,5 L","Manual Honda, p. 1-3"),
            TechItem("Reserva","3,7 L","Manual Honda, p. 1-3"),
            TechItem("Transmissão","6 marchas","Manual Honda, p. 1-4"),
            TechItem("Ignição","CDI digital","Manual Honda, p. 1-4"),
            TechItem("Partida","Elétrica","Manual Honda, p. 1-4")
        )),
        ManualModule("maintenance","Manutenção periódica","Plano de inspeções e ajustes","Capítulo 3", listOf(
            TechItem("Óleo após drenagem","1,5 L","Manual Honda, p. 3-2"),
            TechItem("Óleo após desmontagem","1,8 L","Manual Honda, p. 3-2"),
            TechItem("Óleo indicado no documento","Mobil Supermoto 4T · SAE 20W-50 · API SF","Manual Honda, p. 3-2","Especificação histórica do documento; confirme a recomendação atual e a compatibilidade."),
            TechItem("Vela","NGK CR8EH-9","Manual Honda, p. 3-2"),
            TechItem("Folga dos eletrodos","0,8–0,9 mm","Manual Honda, p. 3-2"),
            TechItem("Folga de válvulas — admissão","0,12 mm","Manual Honda, p. 3-2"),
            TechItem("Folga de válvulas — escape","0,15 mm","Manual Honda, p. 3-2"),
            TechItem("Marcha lenta","1.400 ± 100 rpm","Manual Honda, p. 3-2"),
            TechItem("Folga da corrente","20–30 mm","Manual Honda, p. 3-2"),
            TechItem("Folga do acelerador","5 mm","Manual Honda, p. 3-2"),
            TechItem("Folga da embreagem","10–20 mm","Manual Honda, p. 3-2"),
            TechItem("Fluido de freio","DOT 4","Manual Honda, p. 3-2"),
            TechItem("Torque do bujão de drenagem","30 N·m","Manual Honda, p. 3-2"),
            TechItem("Torque da vela","12 N·m","Manual Honda, p. 3-2")
        ), listOf(
            "Troca do óleo: a cada 3.000 km, conforme tabela do manual.",
            "Filtro de óleo: troca a cada 6.000 km.",
            "Corrente: verificar, ajustar e lubrificar a cada 1.000 km.",
            "Filtro de ar: limpar a cada 3.000 km e substituir a cada 18.000 km.",
            "Folga de válvulas: verificar e ajustar a cada 3.000 km.",
            "Carburador: ajustar marcha lenta a cada 3.000 km e limpar a cada 6.000 km.",
            "Vela: limpar/ajustar a cada 3.000 km e substituir a cada 12.000 km.",
            "Fluido de freio: substituir a cada 18.000 km."
        )),
        ManualModule("engine","Motor e cabeçote","Cabeçote, válvulas, cilindro, pistão e árvore de manivelas","Capítulos 7, 8 e 12", listOf(
            TechItem("Folga de válvula — admissão","0,12 mm","Manual Honda, p. 3-2"),
            TechItem("Folga de válvula — escape","0,15 mm","Manual Honda, p. 3-2"),
            TechItem("Folga pistão/cilindro","0,030–0,060 mm","Manual Honda, p. 1-7"),
            TechItem("Limite pistão/cilindro","0,23 mm","Manual Honda, p. 1-7"),
            TechItem("Folga das extremidades do 1º anel","0,15–0,30 mm","Manual Honda, p. 1-7")
        ), listOf("As medidas pertencem à configuração original descrita no manual Honda XR250 de 2001. Não usar para montar o conjunto 300 cc sem dados do fabricante do kit e medição das peças.")),
        ManualModule("fuel","Alimentação e carburador","Carburador original, filtro de ar e admissão","Capítulo 5", listOf(
            TechItem("Identificação do carburador","VEA1A","Manual Honda, p. 1-5"),
            TechItem("Giclê principal","142","Manual Honda, p. 1-5"),
            TechItem("Giclê de marcha lenta","45","Manual Honda, p. 1-5"),
            TechItem("Parafuso de mistura — abertura inicial","3 voltas para fora","Manual Honda, p. 1-5"),
            TechItem("Nível da bóia","18,5 mm","Manual Honda, p. 1-5"),
            TechItem("Marcha lenta","1.400 ± 100 rpm","Manual Honda, p. 1-5")
        ), listOf("Os dados são do carburador original VEA1A. Não são regulagens para o PWK 34 genérico informado na adaptação 300 cc. Registrar fabricante, giclês, agulha, posição do clip e medições reais.")),
        ManualModule("lubrication","Lubrificação","Óleo, bomba e circuito de lubrificação","Capítulo 4", listOf(
            TechItem("Capacidade após drenagem","1,5 L","Manual Honda, p. 1-5"),
            TechItem("Capacidade após troca do filtro","1,5 L","Manual Honda, p. 1-5"),
            TechItem("Capacidade após desmontagem","1,8 L","Manual Honda, p. 1-5"),
            TechItem("Viscosidade indicada","SAE 20W-50","Manual Honda, p. 1-5"),
            TechItem("Folga entre rotores da bomba","0,15 mm padrão · 0,20 mm limite","Manual Honda, p. 1-5")
        )),
        ManualModule("clutch","Embreagem e câmbio","Embreagem multidisco, seletor e transmissão","Capítulos 9 e 11", listOf(
            TechItem("Folga livre da alavanca","10–20 mm","Manual Honda, p. 1-8"),
            TechItem("Transmissão","6 marchas","Manual Honda, p. 1-4"),
            TechItem("Torque porca-trava da embreagem","108 N·m","Manual Honda, capítulo 9","Conferir o ponto exato de aplicação no procedimento.")
        )),
        ManualModule("electrical","Sistema elétrico","Bateria, carga, partida, ignição e iluminação","Capítulos 13 a 20", listOf(
            TechItem("Bateria","12 V – 6 Ah","Manual Honda, p. 1-11"),
            TechItem("Alternador","0,204 kW a 5.000 rpm","Manual Honda, p. 1-11"),
            TechItem("Vela","NGK CR8EH-9","Manual Honda, p. 1-11"),
            TechItem("Folga da vela","0,8–0,9 mm","Manual Honda, p. 1-11")
        ), listOf("O diagrama elétrico integral está no capítulo 20 do arquivo enviado.")),
        ManualModule("chassis","Chassi, rodas e suspensão","Direção, rodas, rolamentos e suspensão","Capítulos 2, 14 e 15", listOf(
            TechItem("Pneu dianteiro original","90/90–21 54 S","Manual Honda, p. 1-3"),
            TechItem("Pneu traseiro original","120/80–18 62 S","Manual Honda, p. 1-3"),
            TechItem("Suspensão dianteira","Garfo telescópico · curso 245 mm","Manual Honda, p. 1-3"),
            TechItem("Suspensão traseira","PRO-LINK","Manual Honda, p. 1-3")
        )),
        ManualModule("brakes","Freios","Freio dianteiro hidráulico e traseiro a tambor","Capítulo 16", listOf(
            TechItem("Freio dianteiro","Disco hidráulico","Manual Honda, p. 1-3"),
            TechItem("Freio traseiro","Tambor mecânico","Manual Honda, p. 1-3"),
            TechItem("Fluido","DOT 4","Manual Honda, p. 3-2")
        )),
        ManualModule("troubleshooting","Diagnóstico de defeitos","Roteiros de verificação por sintoma","Capítulo 21", emptyList(), listOf(
            "O capítulo 21 apresenta diagnósticos para motor que não dá partida, falta de potência, baixo desempenho em baixas/altas rotações e dirigibilidade inadequada.",
            "Siga a sequência de verificações do manual e confirme o estado real dos componentes antes de substituir peças."
        )),
        ManualModule("conversion","Adaptação 300 cc","Ficha independente da preparação instalada","Dados do proprietário — pendente de confirmação", listOf(
            TechItem("Cilindrada","300 cc informados pelo proprietário","Relato do proprietário","Confirmar fabricante/código do kit, diâmetro real do cilindro e curso do virabrequim."),
            TechItem("Carburador","PWK 34 genérico informado","Relato do proprietário","Fabricante, modelo, giclês e calibração ainda não confirmados."),
            TechItem("Comando","Original informado","Relato do proprietário"),
            TechItem("Caixa de ar","Original informada","Relato do proprietário"),
            TechItem("Escapamento","Original informado","Relato do proprietário"),
            TechItem("Combustível","Gasolina comum informada","Relato do proprietário")
        ), listOf("Os documentos recebidos não trazem ficha técnica identificada do kit 300 cc ou do PWK instalado. Torques, folgas, taxa de compressão, giclês e intervalos específicos permanecem pendentes. Não reutilizar automaticamente valores do motor original."))
    )
    val maintenanceTasks = listOf(
        "Conferir nível e condição do óleo","Verificar vazamentos de combustível e óleo","Inspecionar filtro de ar",
        "Verificar vela e cabo de ignição","Conferir folga do acelerador","Conferir folga da embreagem",
        "Verificar corrente, folga, alinhamento e lubrificação","Inspecionar pastilhas, disco e freio traseiro",
        "Conferir pressão e estado dos pneus conforme a configuração instalada","Verificar iluminação, sinalização e buzina",
        "Inspecionar rolamentos, direção e suspensão"
    )
}
