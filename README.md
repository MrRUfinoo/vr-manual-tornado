# VR Manual – Honda Tornado

Aplicativo Android offline para consulta técnica e histórico de manutenção da Honda XR 250 Tornado 2004.

## Escopo técnico
- **Tornado 250 original:** especificações confirmadas por documentação de fábrica correspondente ao modelo/ano.
- **Adaptação 300 cc:** dados específicos dos componentes instalados na motocicleta do proprietário, sem misturar medidas com a configuração original.

## Módulos
Motor; câmbio e embreagem; alimentação/carburador; elétrica e diagramas; chassi, suspensão e rodas; freios; preparação 300 cc.

## Política de confiabilidade
Torques, folgas, medidas, capacidades e intervalos não serão inventados. Cada informação técnica deverá indicar sua origem: manual de fábrica, documento técnico fornecido, medição/observação do proprietário ou dado ainda não confirmado.

## Compilação
O GitHub Actions compila automaticamente um APK de depuração a cada push na branch `main` e também pode ser iniciado manualmente em **Actions → Android APK → Run workflow**. O APK fica disponível em **Artifacts** por 14 dias.

## Tecnologias
Kotlin, Jetpack Compose e Android SDK. O aplicativo está sendo estruturado para uso offline.
