# VR Manual – Honda Tornado

Aplicativo Android offline para consulta e registro de manutenção da Honda XR 250 Tornado 2004.

## Estado da versão 0.2.0
- Interface escura adaptada para celular.
- Seleção separada entre **XR 250 original** e **adaptação 300 cc**.
- Módulos técnicos com dados transcritos e referência de página.
- Pesquisa offline nos dados cadastrados.
- Checklist de inspeção.
- Histórico de serviços armazenado localmente no aparelho.
- Identificação da fonte e avisos quando a informação ainda não foi confirmada.

## Fonte documental incorporada
Os primeiros dados foram transcritos dos PDFs enviados pelo proprietário, identificados como **Manual de Serviços Honda XR250 — Moto Honda da Amazônia Ltda., 2001**. A publicação não deve ser tratada automaticamente como confirmação de todas as especificações do ano/modelo 2004. A aplicabilidade deve ser conferida antes do serviço.

## Separação das configurações
- **XR 250 original:** dados técnicos atribuídos ao manual de serviços recebido.
- **Adaptação 300 cc:** ficha baseada apenas nos dados informados pelo proprietário. Fabricante/código do kit, medidas reais do conjunto e calibração do PWK 34 ainda precisam ser documentados.

Torques, folgas, medidas, capacidades e intervalos não serão inventados nem transferidos automaticamente de uma configuração para outra. Cada informação deve indicar sua origem: manual, documento técnico, relato/medição do proprietário ou pendência de confirmação.

## Compilação do APK
O GitHub Actions executa a compilação de depuração a cada push na branch `main` e manualmente em **Actions → Android APK → Run workflow**. O arquivo APK fica em **Artifacts** por 14 dias.

## Tecnologias
Kotlin, Jetpack Compose, Android SDK, SharedPreferences para dados locais básicos. A versão atual não exige conexão de internet para consulta e registro local.
