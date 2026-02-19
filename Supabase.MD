# Supabase no `partner-app`

Este documento explica **como a integração com Supabase foi implementada** no projeto Kotlin Multiplatform (`partner-app`) e **como ela funciona em runtime**.

---

## 1) Objetivo da implementação

A integração foi estruturada para:

- centralizar a criação do cliente Supabase;
- evitar uso do cliente antes da inicialização;
- manter configuração compatível com KMP usando `expect/actual`;
- preservar o schema padrão `partner` nas operações do Postgrest.

---

## 2) Arquitetura da integração

### 2.1 `SupabaseConfig` (núcleo da configuração)

Arquivo: `composeApp/src/commonMain/kotlin/com/boxcity/app/data/service/SupabaseConfig.kt`

Responsabilidades:

- criar e armazenar uma instância única de `SupabaseClient`;
- expor `initialize(supabaseUrl, supabaseAnonKey)` para inicialização explícita;
- proteger inicialização concorrente com `Mutex`;
- definir `defaultSchema = "partner"` no Postgrest;
- lançar erro descritivo caso `client` seja usado antes de inicializar.

### 2.2 `SupabaseSettings` (configuração por plataforma)

Arquivos:

- `composeApp/src/commonMain/kotlin/com/boxcity/app/platform/SupabaseSettings.kt`
- `composeApp/src/androidMain/kotlin/com/boxcity/app/platform/SupabaseSettings.android.kt`
- `composeApp/src/iosMain/kotlin/com/boxcity/app/platform/SupabaseSettings.ios.kt`

Responsabilidades:

- declarar no `commonMain` um contrato `expect` com `url` e `anonKey`;
- fornecer `actual` para Android e iOS com os valores concretos;
- permitir manter API única no código compartilhado.

### 2.3 Inicialização no startup do app

Arquivo: `composeApp/src/commonMain/kotlin/com/boxcity/app/App.kt`

Fluxo:

1. `App()` executa `SupabaseConfig.initialize(...)` em `LaunchedEffect(Unit)`;
2. enquanto inicializa, mostra um `CircularProgressIndicator`;
3. após concluir, renderiza a navegação principal (`AppNavigation`).

Isso evita race condition onde ViewModels/Services tentam usar o cliente antes da criação.

---

## 3) Como os services usam o Supabase

Os serviços de dados (ex.: `AuthService`, `UnitService`, `SpecialistService`) acessam:

```kotlin
SupabaseConfig.client
```

Exemplos de uso:

- Auth: `SupabaseConfig.client.auth...`
- Postgrest: `SupabaseConfig.client.postgrest.from("...")...`

Como o `defaultSchema` está em `partner`, as operações do Postgrest usam esse schema por padrão.

---

## 4) Funcionamento em runtime (passo a passo)

1. App inicia.
2. `App()` chama `SupabaseConfig.initialize(url, anonKey)`.
3. `SupabaseClient` é criado uma única vez.
4. Plugins instalados:
   - `Auth`
   - `Postgrest` com schema `partner`
5. UI principal só é exibida após a inicialização.
6. Services/repositories passam a operar normalmente com `SupabaseConfig.client`.

---

## 5) Tratamento de erros e segurança atual

- Se algum fluxo tentar acessar `SupabaseConfig.client` antes de inicializar, ocorre erro explícito com mensagem orientando chamar `initialize`.
- A inicialização é idempotente e thread-safe (dupla checagem + `Mutex`).
- Atualmente `url` e `anonKey` estão definidos nas implementações `actual` de plataforma.

---

## 6) Próxima melhoria recomendada

Para produção, recomenda-se remover chave hardcoded e ler de configuração externa:

- Android: `BuildConfig`/Gradle properties;
- iOS: `Info.plist`/xcconfig.

Mantendo o mesmo `SupabaseSettings`, o restante da arquitetura não precisa mudar.

---

## 7) Resumo

A integração ficou desacoplada e compatível com KMP:

- inicialização centralizada;
- configuração por plataforma com `expect/actual`;
- schema `partner` aplicado no Postgrest;
- proteção contra uso prematuro do cliente.
