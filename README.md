# 📦 KMP Seed Project — Compose Multiplatform

> Um projeto base (Seed) limpo e configurado com **Kotlin Multiplatform (KMP)** e **Compose Multiplatform** para Android e iOS. Inclui estrutura de autenticação básica e arquitetura MVVM pronta para expansão.

---

## 🚀 Funcionalidades do Seed

- **Arquitetura MVVM** sólida e desacoplada.
- **Estrutura de Data Layer** com Repositories, Services e Models.
- **Autenticação** pré-configurada (Service e Repository).
- **Navegação** configurada com Jetpack Navigation para Compose.
- **Tema** base configurado (Material 3).

---

## 📱 Telas Incluídas

| Tela | Descrição |
|------|-----------|
| **LoginScreen** | Tela de exemplo com formulário de e-mail e senha, gerenciamento de estado (Loading, Error) e validação básica. |

---

## 🏗️ Estrutura do Projeto

```text
seed-project/
├── build.gradle.kts              # Configuração raiz
├── settings.gradle.kts           # Identificação do projeto
├── composeApp/                   # Módulo principal (compartilhado)
│   ├── build.gradle.kts          # Configurações Android + iOS
│   └── src/
│       ├── commonMain/           # 🔗 Código compartilhado
│       │   └── kotlin/com/boxcity/app/
│       │       ├── App.kt                # Entry point
│       │       ├── model/                # 📦 UI States
│       │       ├── viewmodel/            # 🧠 Lógica de Negócio (StateFlow)
│       │       ├── screens/              # 📱 Interfaces (Composables)
│       │       ├── components/           # � Widgets reutilizáveis
│       │       ├── navigation/           # 🗺️ Rotas
│       │       ├── data/                 # 💾 Camada de Dados
│       │       │   ├── model/            # DTOs
│       │       │   ├── repository/       # Interfaces e Implementações
│       │       │   ├── service/          # Chamadas externas (API/Supabase)
│       │       │   └── store/            # Gerenciamento de sessão global
│       │       └── theme/                # 🎨 Cores e Tipografia
│       │
│       ├── androidMain/          # 🤖 Específico Android
│       └── iosMain/              # 🍎 Específico iOS
└── iosApp/                       # Projeto Xcode (iOS)
```

---

## 🌱 Como Configurar este Seed (Renomear)

Para transformar este seed no seu novo produto, siga os passos abaixo para renomear pacotes e identificadores:

### 1. Renomear Identificadores do Projeto

1. **Settings Gradle**:
   - Abra `settings.gradle.kts` na raiz.
   - Altere: `rootProject.name = "SeuNovoNome"`.

2. **Build Gradle (App)**:
   - Abra `composeApp/build.gradle.kts`.
   - Na seção `android`, altere `namespace` para seu novo pacote (ex: `com.suaempresa.app`).
   - Na seção `defaultConfig`, altere `applicationId` para o mesmo pacote.

### 2. Renomear Pacotes de Código

1. **Mover Diretórios**:
   - Navegue até `composeApp/src/commonMain/kotlin/`.
   - Renomeie a estrutura de pastas `com/boxcity/app` para `com/suaempresa/app`.
   - Repita o processo para `composeApp/src/androidMain/kotlin/` e `composeApp/src/iosMain/kotlin/`.

2. **Refatorar Imports**:
   - Use a função "Replace in Files" (Ctrl+Shift+R ou Cmd+Shift+R) da sua IDE.
   - Procure por: `com.boxcity.app`
   - Substitua por: `com.suaempresa.app` (ou o nome que você escolheu).
   - Execute a substituição em todo o projeto.

---

## � Como Alterar os Ícones e Nome do App

### 🤖 Android

1. **Ícones**:
   - Navegue até `composeApp/src/androidMain/res/`.
   - Substitua os arquivos nas pastas `mipmap-*` (mdpi, hdpi, xhdpi, etc.) pelos seus ícones (`ic_launcher.png` e `ic_launcher_round.png`).

2. **Nome Visível**:
   - Abra `composeApp/src/androidMain/res/values/strings.xml`.
   - Altere o valor de `app_name`.

### 🍎 iOS

1. **Ícones**:
   - Abra o projeto `iosApp/iosApp.xcodeproj` no Xcode preferencialmente.
   - Vá em `Assets.xcassets` > `AppIcon`.
   - Arraste suas novas imagens para os slots correspondentes (1x, 2x, 3x).
   - *Alternativa manual*: Substitua os arquivos em `iosApp/iosApp/Assets.xcassets/AppIcon.appiconset`.

2. **Nome Visível**:
   - No Xcode, nas configurações do projeto (Target `iosApp`), aba `General`, altere o campo `Display Name`.
   - Ou edite o arquivo `iosApp/iosApp/Info.plist` chave `CFBundleDisplayName`.

---

## �️ Tecnologias Principais

| Tecnologia | Versão |
|------------|--------|
| Kotlin | 2.1.0 |
| Compose Multiplatform | 1.7.3 |
| Android compileSdk | 35 |
| Gradle | 8.11.1 |

---

## � Como Executar

### Pré-requisitos
- JDK 17+
- Android Studio Ladybug+ (com plugin KMP)
- Xcode 15+ (para iOS)

### Android
```bash
./gradlew :composeApp:installDebug
```

### iOS
Abra `iosApp/iosApp.xcodeproj` no Xcode e execute (⌘ + R) ou via terminal:
```bash
./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64
```

---
