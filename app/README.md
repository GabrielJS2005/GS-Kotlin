# 📱 AegisOrbit Responder — App Android (Kotlin)

<div align="center">

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=material-design&logoColor=white)

</div>

---

## 📋 Sumário

- [Sobre o App](#-sobre-o-app)
- [Integrantes do Grupo](#-integrantes-do-grupo)
- [Vídeo de Apresentação](#-vídeo-de-apresentação)
- [Recursos e Tecnologias Utilizados](#-recursos-e-tecnologias-utilizados)
- [Como o Código Foi Estruturado](#-como-o-código-foi-estruturado)
- [Explicação Didática do Código](#-explicação-didática-do-código)
    - [1. Ponto de Entrada — MainActivity](#1-ponto-de-entrada--mainactivity)
    - [2. Modelo de Dados — Station.kt](#2-modelo-de-dados--stationkt)
    - [3. Sistema de Rotas — AegisRoutes.kt](#3-sistema-de-rotas--aegisrouteskt)
    - [4. Grafo de Navegação — AegisNavHost.kt](#4-grafo-de-navegação--aegisnavhostkt)
    - [5. Tela 1 — DashboardScreen.kt](#5-tela-1--dashboardscreenkt)
    - [6. Tela 2 — StationMonitorScreen.kt](#6-tela-2--stationmonitorscreenkt)
    - [7. Tela 3 — DisasterDetailScreen.kt](#7-tela-3--disasterdetailscreenkt)
- [Fluxo de Telas](#-fluxo-de-telas)

---

## 🌊 Sobre o App

O **AegisOrbit Responder** é o aplicativo mobile da solução AegisOrbit, desenvolvido em **Kotlin** com **Jetpack Compose** para a **Global Solution**. Ele é utilizado por agentes da Defesa Civil em campo para monitorar dados de telemetria de satélites de altimetria (**Jason-3** e **Sentinel-6**) e acionar sinalizadores de emergência quando necessário.

O app exibe estações de monitoramento orbital com identificação visual de risco, filtragem interativa e acionamento de alertas de evacuação.

---

## 👥 Integrantes do Grupo

| Nome               | RM           
|--------------------|--------------
| [Gabriel José]     | RM: [556695] 
| [Lucas Vendramini] | RM: [556161] 
| [Gabriel Doná]     | RM: [558142] 

---

## 🎬 Vídeo de Apresentação

[![Assista ao Vídeo](https://img.shields.io/badge/▶_Assistir_Apresentação-FF0000?style=for-the-badge&logo=youtube)](https://youtu.be/couV5j9pcKk?feature=shared)

---

## 🛠️ Recursos e Tecnologias Utilizados

O projeto faz uso de um conjunto moderno de bibliotecas e padrões do ecossistema Android. Cada tecnologia tem um papel específico:

### Kotlin
A linguagem principal do projeto. Kotlin é a linguagem oficial do Android, e oferece recursos como:
- **`data class`**: cria classes de dados automaticamente, gerando `equals()`, `hashCode()`, `toString()` e `copy()`.
- **`sealed interface`**: define um conjunto fechado de tipos possíveis, muito útil para representar rotas de navegação.
- **`data object`**: como `data class`, mas para objetos únicos (singleton) sem propriedades.
- **Lambdas e funções de ordem superior**: permitem passar funções como parâmetros, tornando a navegação entre telas muito limpa.
- **`by remember { mutableStateOf(...) }`**: delega a leitura de uma propriedade para um estado reativo do Compose.

### Jetpack Compose
Framework declarativo de UI do Android. Em vez de usar arquivos XML para desenhar a tela, tudo é escrito em código Kotlin como **funções anotadas com `@Composable`**. O Compose reconstrói automaticamente apenas as partes da tela que dependem de dados que mudaram.

### Material Design 3 (Material 3)
Sistema de design do Google usado para criar interfaces bonitas e consistentes. Fornece componentes prontos como:
- `Scaffold`: estrutura de tela com TopAppBar, conteúdo e FAB.
- `TopAppBar`: barra superior com título e cores configuráveis.
- `Card`: cartão com elevação e cor de fundo.
- `Button` / `Switch`: controles interativos.
- `MaterialTheme.colorScheme`: paleta de cores configurável globalmente.

### Navigation Compose (Type-Safe Navigation)
Biblioteca que gerencia a navegação entre telas de forma declarativa. A versão utilizada (**2.8.0**) suporta **rotas tipadas** com `@Serializable`, eliminando a necessidade de passar argumentos como strings cruas (o que era propenso a erros).

### kotlinx-serialization
Biblioteca da JetBrains para serializar objetos Kotlin. É usada aqui para transformar as rotas de navegação (objetos Kotlin) em strings de forma automática e segura, permitindo passar dados complexos entre telas.

---

## 🏗️ Como o Código Foi Estruturado

O projeto segue uma organização em **camadas por responsabilidade**, separando claramente o modelo, a navegação e as telas:

```
app/src/main/
├── AndroidManifest.xml              → Configuração do app para o Android OS
└── java/.../gs_indstriaespacial/
    │
    ├── MainActivity.kt              → PONTO DE ENTRADA: inicia o Compose e o NavHost
    │
    ├── model/
    │   └── Station.kt               → MODELO: define os dados de uma estação orbital
    │
    ├── navigation/
    │   ├── AegisRoutes.kt           → ROTAS: define os "endereços" de cada tela
    │   └── AegisNavHost.kt          → NAVEGAÇÃO: conecta as rotas às telas correspondentes
    │
    └── screens/
        ├── DashboardScreen.kt       → TELA 1: apresentação e entrada no sistema
        ├── StationMonitorScreen.kt  → TELA 2: lista de estações com filtro
        └── DisasterDetailScreen.kt  → TELA 3: detalhe da estação e acionamento de alerta
```

**Fluxo de dados:**
```
MainActivity
    └── AegisNavHost (gerencia a navegação)
            ├── DashboardScreen (recebe: callback de navegação)
            ├── StationMonitorScreen (recebe: callback com dados da estação)
            └── DisasterDetailScreen (recebe: dados da estação como parâmetros)
```

---

## 📖 Explicação Didática do Código

---

### 1. Ponto de Entrada — `MainActivity`

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AegisNavHost()
            }
        }
    }
}
```

**O que faz:**
A `MainActivity` é o ponto de entrada do app Android — é a primeira tela que o sistema operacional abre. Toda activity que usa Jetpack Compose herda de `ComponentActivity`.

**Linha por linha:**
- `override fun onCreate(...)`: sobrescreve o método do ciclo de vida Android que é chamado quando a Activity é criada.
- `setContent { }`: substitui o antigo `setContentView(R.layout.xml)` — agora, em vez de inflar um XML, passamos funções `@Composable` diretamente.
- `MaterialTheme { }`: envolve todo o conteúdo no tema Material 3, disponibilizando as cores, tipografia e formas configuradas globalmente para todos os componentes filhos.
- `AegisNavHost()`: chama o componente que gerencia toda a navegação do app. É o único componente inserido na tela — ele mesmo decide qual tela mostrar.

---

### 2. Modelo de Dados — `Station.kt`

```kotlin
data class Station(
    val id: String,
    val name: String,
    val waterLevel: Float,
    val riskCategory: String,
    val alertDescription: String
)

val mockStations = listOf(
    Station("J3-SP-01", "Jason-3 (Litoral SP)", 1.2f, "Normal",
        "Taxa de variação em 3 milímetros por ano. Dentro do padrão."),
    Station("S6-RJ-02", "Sentinel-6 (Guanabara)", 2.8f, "Alerta",
        "Anomalia de altura dinâmica detectada. Monitoramento contínuo sugerido."),
    Station("J3-PE-03", "Jason-3 (Recife)", 4.5f, "Crítico",
        "Risco altíssimo. Elevação extrema com provável inundação portuária nas próximas 2h."),
    Station("S6-SC-04", "Sentinel-6 (Itajaí)", 1.0f, "Normal",
        "Nível do mar regular. Nenhuma intercorrência climática apontada.")
)
```

**O que faz:**
Define a **estrutura de dados** de uma estação orbital e fornece uma lista de dados simulados (mock) para popular o app.

**Conceitos utilizados:**

- **`data class`**: palavra-chave do Kotlin que cria uma classe de dados. O compilador gera automaticamente `equals()`, `hashCode()`, `toString()` e `copy()`. Ideal para representar dados imutáveis.
- **`val`**: declara propriedades imutáveis (só leitura), reforçando que os dados de uma estação não devem mudar após criados.
- **`val mockStations = listOf(...)`**: cria uma lista imutável de estações no nível do arquivo (fora de qualquer classe), tornando-a acessível como uma espécie de "repositório de dados" simples para fins de demonstração.
- **`1.2f`**: o sufixo `f` indica que o número é do tipo `Float` (ponto flutuante de precisão simples), necessário porque o campo `waterLevel` foi declarado como `Float`.

**Campos da `Station`:**

| Campo | Tipo | Significado |
|-------|------|-------------|
| `id` | String | Identificador orbital único (ex: `"J3-SP-01"`) |
| `name` | String | Nome descritivo do satélite e localização |
| `waterLevel` | Float | Nível do mar captado em metros |
| `riskCategory` | String | Classificação: `"Normal"`, `"Alerta"` ou `"Crítico"` |
| `alertDescription` | String | Diagnóstico textual completo da situação |

---

### 3. Sistema de Rotas — `AegisRoutes.kt`

```kotlin
sealed interface AegisRoutes {

    @Serializable
    data object Dashboard : AegisRoutes

    @Serializable
    data object StationMonitor : AegisRoutes

    @Serializable
    data class DisasterDetail(
        val stationId: String,
        val waterLevel: Float,
        val riskCategory: String,
        val alertDescription: String
    ) : AegisRoutes
}
```

**O que faz:**
Define os "endereços" de cada tela do app de forma tipada e segura. É o equivalente a definir as URLs de uma aplicação web, mas para navegação mobile.

**Conceitos utilizados:**

- **`sealed interface`**: uma interface "selada", ou seja, todos os tipos que a implementam devem estar declarados no mesmo arquivo. Isso diz ao compilador exatamente quais telas (rotas) existem — o compilador pode verificar se todos os casos foram tratados.
- **`@Serializable`**: anotação da biblioteca `kotlinx-serialization`. Permite que o Navigation Compose converta automaticamente cada rota (objeto Kotlin) em uma string interna para gerenciar a pilha de navegação — sem que o desenvolvedor precise serializar nada manualmente.
- **`data object Dashboard`**: uma rota sem parâmetros (o Dashboard não precisa receber dados para ser exibido). `data object` é um singleton com igualdade por valor.
- **`data class DisasterDetail(...)`**: uma rota **com parâmetros**. Quando navegamos para o Detalhe, precisamos passar os dados da estação selecionada. A `data class` permite isso de forma estruturada e tipada — sem risco de enviar um dado de tipo errado.

**Por que não usar strings?**
Na abordagem antiga (antes do Navigation 2.8), as rotas eram definidas como strings como `"detail/{id}/{level}"` e os argumentos eram extraídos manualmente. Isso era frágil e propenso a erros de digitação. Com `@Serializable`, o sistema garante type-safety em tempo de compilação.

---

### 4. Grafo de Navegação — `AegisNavHost.kt`

```kotlin
@Composable
fun AegisNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AegisRoutes.Dashboard
    ) {
        composable<AegisRoutes.Dashboard> {
            DashboardScreen(
                onNavigateToMonitor = {
                    navController.navigate(AegisRoutes.StationMonitor)
                }
            )
        }

        composable<AegisRoutes.StationMonitor> {
            StationMonitorScreen(
                onNavigateToDetail = { id, level, category, desc ->
                    navController.navigate(
                        AegisRoutes.DisasterDetail(
                            stationId = id,
                            waterLevel = level,
                            riskCategory = category,
                            alertDescription = desc
                        )
                    )
                }
            )
        }

        composable<AegisRoutes.DisasterDetail> { backStackEntry ->
            val detailRoute: AegisRoutes.DisasterDetail = backStackEntry.toRoute()

            DisasterDetailScreen(
                stationId = detailRoute.stationId,
                waterLevel = detailRoute.waterLevel,
                riskCategory = detailRoute.riskCategory,
                alertDescription = detailRoute.alertDescription,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
```

**O que faz:**
O `AegisNavHost` é o **gerente de navegação** do app. Ele mapeia cada rota definida em `AegisRoutes` a uma tela específica e define o que acontece quando o usuário navega para frente ou para trás.

**Conceitos utilizados:**

- **`rememberNavController()`**: cria e mantém um `NavController` ao longo do ciclo de vida do Compose. O `NavController` é o objeto que, de fato, executa as navegações (como `navigate()` e `popBackStack()`).
- **`NavHost(...)`**: componente Compose que hospeda o grafo de navegação. O `startDestination` define qual rota é exibida ao abrir o app.
- **`composable<AegisRoutes.Dashboard> { }`**: registra uma entrada no grafo de navegação para a rota `Dashboard`. O bloco dentro é a função `@Composable` que será renderizada quando o usuário estiver nessa rota.
- **Passagem de callbacks (lambdas)**: cada tela recebe funções de navegação como parâmetros (ex: `onNavigateToMonitor`). Isso é um padrão importante — as telas **não conhecem o NavController diretamente**. Elas apenas "avisam" que o usuário quer navegar, e o NavHost decide o que fazer. Isso mantém as telas independentes e testáveis.
- **`backStackEntry.toRoute()`**: extrai os parâmetros tipados da rota atual. Como `DisasterDetail` é uma `data class @Serializable`, o Navigation Compose consegue desserializar automaticamente os dados passados na navegação, retornando um objeto `AegisRoutes.DisasterDetail` com todos os campos preenchidos.
- **`navController.popBackStack()`**: remove a tela atual da pilha de navegação, voltando para a tela anterior (equivalente ao botão "Voltar" do Android).

---

### 5. Tela 1 — `DashboardScreen.kt`

```kotlin
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onNavigateToMonitor: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AegisOrbit Responder") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Sea Level Monitoring System",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Telemetria de satélites (Jason-3 e Sentinel-6)...",
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = onNavigateToMonitor,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Acessar Dados Orbitais", fontSize = 18.sp)
            }
        }
    }
}
```

**O que faz:**
Exibe a tela inicial do app — uma tela de apresentação simples com o nome do sistema, uma descrição e um botão de acesso.

**Conceitos utilizados:**

- **`@Composable`**: anotação que transforma uma função Kotlin em um componente de UI do Jetpack Compose. O Compose só pode chamar funções `@Composable` dentro de outras funções `@Composable`.
- **`@OptIn(ExperimentalMaterial3Api::class)`**: indica que estamos usando APIs que ainda podem mudar. `TopAppBar` é uma API experimental do Material 3 e requer essa anotação.
- **`onNavigateToMonitor: () -> Unit`**: parâmetro do tipo função. O Dashboard não sabe **para onde** vai navegar — ele só sabe que, ao clicar no botão, deve chamar essa função. Quem define o que acontece é o `AegisNavHost`. Isso é o padrão de **inversão de controle** aplicado à navegação.
- **`Scaffold`**: componente estrutural que organiza a tela em regiões (topBar, content, bottomBar, FAB). Ele aplica automaticamente os `paddingValues` para que o conteúdo não fique atrás da TopAppBar ou da barra de status do sistema.
- **`TopAppBar`**: barra azul no topo da tela. As cores são definidas usando `MaterialTheme.colorScheme.primary` (cor principal do tema) e `.onPrimary` (cor do texto sobre o fundo primário).
- **`Column`**: layout que empilha os filhos verticalmente. O `Modifier.fillMaxSize()` faz a column ocupar toda a tela. `horizontalAlignment = Alignment.CenterHorizontally` centraliza os filhos horizontalmente.
- **`Arrangement.Center`**: distribui os filhos ao centro do eixo principal (vertical), centralizando todo o conteúdo na tela.
- **`Spacer`**: componente vazio que cria espaço entre outros elementos (equivalente a `margin` no XML).
- **`Button(onClick = onNavigateToMonitor)`**: ao ser clicado, executa a lambda recebida como parâmetro, que por sua vez chama `navController.navigate(...)` lá no NavHost.

---

### 6. Tela 2 — `StationMonitorScreen.kt`

```kotlin
@Composable
fun StationMonitorScreen(
    onNavigateToDetail: (String, Float, String, String) -> Unit
) {
    var filterCritical by remember { mutableStateOf(false) }

    val displayedStations = if (filterCritical) {
        mockStations.filter { it.riskCategory == "Crítico" || it.riskCategory == "Alerta" }
    } else {
        mockStations
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Monitor de Estações") }, ...) }
    ) { paddingValues ->
        Column(...) {
            Row(...) {
                Text("Filtrar: Apenas Alertas", fontWeight = FontWeight.SemiBold)
                Switch(checked = filterCritical, onCheckedChange = { filterCritical = it })
            }
            LazyColumn(...) {
                items(displayedStations) { station ->
                    StationCard(station, onNavigateToDetail)
                }
            }
        }
    }
}
```

**O que faz:**
Lista todas as estações de monitoramento orbital. Permite filtrar apenas as que estão em estado de alerta ou crítico, e navega para o detalhe ao tocar em uma estação.

**Conceitos utilizados:**

- **`var filterCritical by remember { mutableStateOf(false) }`**:
    - `mutableStateOf(false)`: cria um estado reativo inicializado como `false`.
    - `remember { }`: mantém o estado entre recomposições do Compose. Sem `remember`, o estado seria resetado toda vez que a tela redesenhasse.
    - `by`: delega a leitura e escrita do estado à variável `filterCritical` diretamente (sem precisar escrever `.value`).
    - Quando `filterCritical` muda, o Compose recompõe automaticamente os componentes que dependem dele.

- **`val displayedStations = if (filterCritical) { ... } else { ... }`**: lógica de filtragem declarativa. O `if` em Kotlin é uma expressão que retorna um valor. `.filter { }` retorna uma nova lista contendo apenas os elementos que satisfazem a condição dentro das chaves.

- **`Switch(checked = filterCritical, onCheckedChange = { filterCritical = it })`**: componente de alternância (liga/desliga). `checked` define o estado visual atual. `onCheckedChange` recebe o novo valor (`it`) quando o usuário muda o switch e atualiza o estado, disparando a recomposição da lista.

- **`LazyColumn`**: lista que renderiza apenas os itens visíveis na tela (equivalente ao `RecyclerView` do XML). É "lazy" (preguiçosa) pois não cria todos os itens de uma vez. Ideal para listas longas.

- **`items(displayedStations) { station -> ... }`**: DSL do LazyColumn que itera sobre a lista, criando um composable para cada item. A variável `station` representa o item atual da iteração.

```kotlin
@Composable
fun StationCard(station: Station, onNavigateToDetail: (String, Float, String, String) -> Unit) {
    val cardColor = when (station.riskCategory) {
        "Crítico" -> Color(0xFFFFEBEE)
        "Alerta"  -> Color(0xFFFFF8E1)
        else      -> MaterialTheme.colorScheme.surface
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable {
            onNavigateToDetail(station.id, station.waterLevel, station.riskCategory, station.alertDescription)
        },
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = station.name, fontWeight = FontWeight.Bold)
            Text(text = "ID Orbital: ${station.id}")
            Spacer(modifier = Modifier.height(8.dp))
            Row(...) {
                Text(text = "Altura: ${station.waterLevel}m")
                Text(
                    text = station.riskCategory,
                    fontWeight = FontWeight.Bold,
                    color = if (station.riskCategory == "Crítico") Color.Red else Color.DarkGray
                )
            }
        }
    }
}
```

**Conceitos utilizados no `StationCard`:**

- **`when (station.riskCategory) { ... }`**: expressão `when` do Kotlin, equivalente ao `switch` de outras linguagens, mas mais poderoso. Retorna uma cor diferente para cada nível de risco. O `else` cobre todos os casos não listados.
- **`Color(0xFFFFEBEE)`**: cria uma cor a partir de um valor hexadecimal ARGB. `0xFF` = opacidade total (255), seguido dos valores RGB.
- **`Modifier.clickable { ... }`**: torna o Card clicável. Ao tocar, chama `onNavigateToDetail` passando os quatro dados da estação como argumentos — esses dados viajam até o NavHost e são usados para criar a rota `DisasterDetail(...)`.
- **`"ID Orbital: ${station.id}"`**: string template do Kotlin — interpola o valor de `station.id` diretamente na string, sem precisar de concatenação.
- **`if (station.riskCategory == "Crítico") Color.Red else Color.DarkGray`**: expressão condicional inline para definir a cor do texto de risco dinamicamente.
- **`elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)`**: define a sombra do card. `dp` é a unidade de medida independente de densidade de pixels do Android, garantindo o mesmo tamanho visual em telas de diferentes resoluções.

---

### 7. Tela 3 — `DisasterDetailScreen.kt`

```kotlin
@Composable
fun DisasterDetailScreen(
    stationId: String,
    waterLevel: Float,
    riskCategory: String,
    alertDescription: String,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(topBar = { ... }) { paddingValues ->
        Column(...) {
            Button(onClick = onNavigateBack) { Text("← Voltar") }

            Card(colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(...) {
                    Text("Alvo: $stationId", ...)
                    Text("Nível Captado: $waterLevel metros", ...)
                    Text("Classificação: $riskCategory", ...,
                        color = if(riskCategory == "Crítico") Color.Red else Color.Black)
                }
            }

            Text("Diagnóstico Orbital:", fontWeight = FontWeight.Bold)
            Text(alertDescription, ...)

            Spacer(modifier = Modifier.weight(1f))

            if (riskCategory == "Crítico" || riskCategory == "Alerta") {
                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Sinalizador ativado. Equipes de evacuação notificadas via GPS.",
                            Toast.LENGTH_LONG
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth().height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Acionar Sinalizador de Campo", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}
```

**O que faz:**
Exibe o diagnóstico completo de uma estação orbital selecionada. Permite ao agente de campo visualizar o nível do mar captado e, se a situação for crítica ou de alerta, acionar um sinalizador de evacuação.

**Conceitos utilizados:**

- **Parâmetros tipados**: a tela recebe os dados diretamente como parâmetros Kotlin (`stationId: String`, `waterLevel: Float`, etc.) — esses valores foram extraídos da rota `DisasterDetail` pelo NavHost com `backStackEntry.toRoute()`. Não há strings sendo convertidas manualmente.

- **`val context = LocalContext.current`**: em Compose, não temos acesso direto ao `Context` (objeto fundamental do Android que dá acesso a recursos do sistema). Usamos `LocalContext.current` para obtê-lo de dentro de uma função `@Composable`. O `context` é necessário para criar o `Toast`.

- **`Spacer(modifier = Modifier.weight(1f))`**: o `weight(1f)` dentro de uma `Column` faz o `Spacer` ocupar todo o espaço livre disponível — isso "empurra" o botão vermelho para o final da tela, independentemente do tamanho do conteúdo acima. Técnica equivalente ao `flex: 1` do CSS.

- **Renderização condicional com `if`**: o botão vermelho só é adicionado à composição se `riskCategory` for `"Crítico"` ou `"Alerta"`. Esse é um conceito central do Compose — componentes são incluídos ou excluídos da árvore de UI com `if`, sem a necessidade de `visibility = GONE` como no XML.

- **`Toast.makeText(...).show()`**: feedback visual nativo do Android que exibe uma mensagem temporária na parte inferior da tela. Recebe o `context`, a mensagem e a duração (`Toast.LENGTH_LONG` = ~3.5 segundos).

- **`ButtonDefaults.buttonColors(containerColor = Color.Red)`**: personaliza a cor de fundo do botão para vermelho, sobrescrevendo a cor padrão do tema. `Color.White` no texto garante legibilidade sobre o fundo vermelho.

- **`onNavigateBack: () -> Unit`**: callback recebido do NavHost que, ao ser chamado, executa `navController.popBackStack()`, removendo o detalhe da pilha e voltando para a lista de estações.

---

## 📱 Fluxo de Telas

O diagrama abaixo mostra o fluxo completo de navegação do aplicativo Android:

```
┌──────────────────┐    [Botão]     ┌──────────────────┐   [Toque card]  ┌──────────────────┐
│                  │   "Acessar     │                  │                  │                  │
│   Dashboard      │──────────────► │ StationMonitor   │────────────────► │ DisasterDetail   │
│                  │   Orbitais"    │                  │  (passa dados    │                  │
│  Apresentação    │                │  Lista + Filtro  │   da Station)    │ Detalhe + Alerta │
│  do Sistema      │                │                  │                  │                  │
└──────────────────┘                └──────────────────┘                  └──────────────────┘
                                                                                   │
                                                                           [← Voltar]
                                                                                   │
                                                                                   ▼
                                                                          StationMonitor
```

---

### 🖼️ Capturas de Tela

#### Tela 1 — Dashboard

[Tela 1 - Dashboard](images/tela1.png)

---

#### Tela 2 — Monitor de Estações

[Tela 2 - Monitor de Estações](images/tela2.png)

---

#### Tela 2 (filtro ativo) — Apenas Alertas

[Tela 2 - Filtro Ativo](images/tela2filtro.png)

---

#### Tela 3 — Detalhe de Telemetria (Crítico)

[Tela 3 - Detalhe Crítico](images/tela3.png)

---


### Passagem de dados entre telas

| De | Para | Dados passados | Como |
|----|------|----------------|------|
| Dashboard | StationMonitor | Nenhum | `navigate(AegisRoutes.StationMonitor)` |
| StationMonitor | DisasterDetail | `id`, `waterLevel`, `riskCategory`, `alertDescription` | `navigate(AegisRoutes.DisasterDetail(...))` |
| DisasterDetail | StationMonitor | Nenhum (volta) | `popBackStack()` |

---
---

<div align="center">

**📱 AegisOrbit Responder — Defesa Civil nas mãos de quem está em campo**

*Global Solution 2025 — FIAP*

</div>
