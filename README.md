# O que vestir hoje?

Aplicativo Android local para sugerir looks com as peças cadastradas no celular. A versão da entrega usa Jetpack Compose, Room e uma regra de sugestão escrita em Kotlin.

## Funcionalidades da Fase 1

- Cadastro, edição, consulta e exclusão de peças.
- Persistência local com Room.
- Sugestão com peças limpas, ocasião, clima de saída e volta e chuva.
- Camadas com casaco quando o clima ou a diferença de temperatura justificar.
- Registro de peças usadas em um look.
- Filtro de peças esquecidas há pelo menos 90 dias.

## Ferramentas

- Kotlin 2.2.10
- Android Studio
- Jetpack Compose
- Material 3
- Room
- KSP
- Navigation Compose
- Lifecycle ViewModel
- JUnit

## Abrir e executar

1. Instale o Android Studio e o Android SDK.
2. Abra a pasta `App_Armariointeligente_ADS2026`.
3. Aguarde a sincronização do Gradle.
4. Selecione um emulador ou celular com Android 8.0 ou superior.
5. Execute o aplicativo com o botão **Run**.

Os dados ficam em um banco Room dentro do aplicativo e permanecem após fechar e reabrir.

## Testes

No Android Studio, abra a pasta `app/src/test` e execute os testes com **Run 'Tests in ...'**. Também é possível executar:

```powers
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat test
```

## Entrega da dupla

Este repositório contém o trabalho dividido em tarefas. Esta parte implementa K1, K2, K3, K4 e K5.
