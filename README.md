# O que vestir hoje? | App Android

Aplicativo Android para organizar o guarda-roupa e sugerir o look do dia. A pessoa cadastra suas peças (tipo, cor, ocasiões, clima ideal, se serve para chuva e uma foto), informa como vai estar o tempo de manhã e à tarde, e o app monta um look só com peças limpas, com casaco quando a temperatura muda ao longo do dia. Depois de usar o look, as peças vão para o cesto de roupa suja, e o app avisa quais peças estão esquecidas no armário há 90 dias ou mais.

Tudo fica salvo no próprio celular.

Trabalho da disciplina **Fundamentos do Desenvolvimento Mobile** (Uninter, 2026). É a continuação do projeto [API Armário Inteligente](https://github.com/kcaziuk/API_Armariointeligente_ADS2026), de onde vieram o nome, a identidade visual e a primeira versão da regra do look.

## Funcionalidades

- Tela de boas-vindas na primeira abertura, seguida de uma tela para informar nome e cidade (os dois opcionais).
- Saudação com o nome e a cidade na tela Hoje, e opção "Sair", que apaga nome e cidade e mantém as peças.
- Cadastro, consulta, edição e exclusão de peças, com confirmação antes de excluir.
- Foto da peça escolhida pela galeria, que pode ser trocada ou removida.
- Validação no cadastro: nome, cor e pelo menos uma ocasião são obrigatórios.
- Uma peça pode servir para mais de uma ocasião (Casual, Trabalho, Festa, Esporte).
- Sugestão de look pelo tempo de manhã e à tarde, ocasião (ou qualquer ocasião) e chuva.
- Card do clima que muda de cor, ícone e frase conforme as escolhas.
- Casaco quando a temperatura muda ao longo do dia; com calor o dia todo, sem casaco, mesmo com chuva.
- "Outra sugestão" sorteia uma nova combinação.
- Lavanderia: "Usei esse look" marca as peças como sujas, e peças sujas não entram nas sugestões.
- Peças esquecidas: filtro com as peças sem uso há 90 dias ou mais.
- Armário em grade, com filtros Todas, Limpas, Sujas e Esquecidas.
- Persistência local: os dados continuam lá depois de fechar o app.
- Tema claro e escuro.

## Telas

| Tela | O que faz |
| --- | --- |
| Boas-vindas | Apresenta o app na primeira abertura |
| Perfil | Pede nome e cidade, opcionais |
| Hoje | Mostra o clima do dia, recebe manhã, tarde, ocasião e chuva e exibe o look sugerido |
| Armário | Lista as peças em grade, com filtros e um resumo de quantas estão limpas e sujas |
| Cadastro | Cria ou edita uma peça, com foto e validação dos campos obrigatórios |
| Detalhes | Mostra os dados da peça, marca como limpa ou suja, edita e exclui |

## Tecnologias

| Tecnologia | Uso |
| --- | --- |
| Kotlin 2.2.10 | Linguagem |
| Android Studio Rabbit 3 | Ambiente de desenvolvimento |
| Jetpack Compose + Material 3 | Interface |
| Navigation Compose | Navegação entre as telas |
| Room + KSP | Banco de dados local (SQLite) |
| Lifecycle ViewModel | Estado das telas e ligação com o banco |
| SharedPreferences | Nome, cidade e se a boas-vindas já foi vista |
| Coil 3 | Exibição das fotos das peças |
| Photo Picker do Android | Escolha da foto na galeria, sem pedir permissão |
| Fraunces e Inter | Fontes dos títulos e do texto (licença SIL Open Font License) |
| JUnit 4 | Testes automatizados |

## Pré-requisitos

- Android Studio (desenvolvido no Rabbit 3)
- Emulador ou celular com Android 8.0 (API 26) ou superior

## Como executar

1. Clone o repositório:
   ```powershell
   git clone https://github.com/Mariisooares/App_Armariointeligente_ADS2026.git
   ```
2. No Android Studio, abra a pasta do projeto e espere a sincronização do Gradle terminar.
3. Escolha um emulador ou celular e clique em **Run**.

Não há chaves, senhas nem permissões para configurar. Para testar a foto no emulador, arraste uma imagem do computador para a tela do emulador: ela vai para a galeria.

## Dados e privacidade

O app usa Room, que cria o arquivo `armario.db` dentro do aplicativo na primeira execução, com a tabela `pecas`. O banco começa vazio: cadastre algumas peças (pelo menos uma blusa, uma calça, um calçado e um casaco) para ver a sugestão funcionando.

- As ocasiões de cada peça ficam guardadas como texto (ex.: `CASUAL,TRABALHO`) por um conversor do Room.
- A foto escolhida é copiada para a pasta interna do app, então continua aparecendo mesmo se for apagada da galeria.
- O banco está na versão 3; ao atualizar de uma versão antiga do app, as peças cadastradas antes são apagadas uma vez.
- Nome e cidade são opcionais, ficam só no aparelho, não são enviados para lugar nenhum e são apagados ao tocar em "Sair".

## Regra da sugestão de look

| Situação | O que o app faz |
| --- | --- |
| Peças consideradas | Só as limpas e que servem para a ocasião escolhida (ou todas, em "Qualquer") |
| Blusa, calça, calçado e acessório | Clima ideal igual ao mais quente entre manhã e tarde, ou Qualquer |
| Manhã e tarde com climas diferentes | Inclui casaco, escolhido pelo clima mais frio |
| Dia frio | Inclui casaco |
| Dia ameno com chuva | Inclui casaco |
| Calor de manhã e à tarde | Não inclui casaco, mesmo com chuva |
| Chuva | Dá preferência às peças que servem para chuva |
| Faltou blusa, calça ou calçado | A parte fica vazia e aparece um aviso (acessório é opcional) |
| Usei esse look | As peças viram "Suja" e a data de uso é registrada |

No código, a função `sugerirLook` chama a manhã de `saida` e a tarde de `volta`.

Uma peça está **esquecida** quando passaram 90 dias ou mais desde o último uso, ou desde o cadastro, se ela nunca foi usada.

## Estrutura do projeto

```text
app/src/main/java/br/com/oquevestirhoje/app/
  MainActivity.kt          abre o app e aplica o tema
  ArmarioApp.kt            cria o banco e o repositório uma vez só
  modelo/
    Peca.kt                peça, look e as listas de tipo, clima e ocasião
    PecasDeExemplo.kt      peças usadas nas pré-visualizações das telas
  dados/
    ArmarioDatabase.kt     banco Room
    PecaDao.kt             consultas e gravações da tabela pecas
    PecaRepository.kt      ponto único de acesso aos dados
    Converters.kt          conversão das ocasiões para texto
  dominio/
    SugerirLook.kt         regra da sugestão de look
    Esquecidas.kt          regra das peças esquecidas
  ui/
    AppNavegacao.kt        rotas, barra de navegação, preferências e ligação com os ViewModels
    telas/                 Boas-vindas, Perfil, Hoje, Armário, Cadastro e Detalhes
    componentes/           visual da peça, ícones, controle segmentado e foto
    viewmodels/            estado de cada tela
    theme/                 cores, fontes e tema claro e escuro

app/src/main/res/font/     fontes Fraunces e Inter
app/src/test/              testes automatizados
```

## Testes automatizados

No Android Studio, clique com o botão direito em **br (test)**, dentro de `app/src/test`, e escolha **Run 'Tests in 'br''**. Ou, no terminal:

```powershell
.\gradlew.bat test
```

São 15 testes: 14 cobrem as regras do app e 1 é o teste de exemplo criado pelo Android Studio junto com o projeto. Os 14 testes das regras verificam:

- a sugestão de look: casaco quando o clima muda, sem casaco no calor mesmo com chuva, preferência por peças de chuva, filtro por ocasião, peça com várias ocasiões, só peças limpas e armário vazio;
- as peças esquecidas: 89 e 90 dias, e peça nunca usada;
- o registro de uso do look.

## Uso de inteligência artificial

Usamos um assistente de inteligência artificial como apoio na criação dos wireframes e do protótipo visual das telas e, durante o desenvolvimento, para tirar dúvidas e sugerir e revisar trechos de código. Todo o código foi lido, testado no emulador e ajustado pela dupla, e as decisões de escopo, nome, regras do look e visual foram nossas.

## Autoras

- Kely Fabiana Caziuk
- Mariana Oliveira Soares da Silva

