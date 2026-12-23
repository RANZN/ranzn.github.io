# Project Context — `ranzn.github.io`

## 1. Overview
- **What it is:** Personal developer portfolio for **Prakash Ranjan** (`https://ranzn.github.io`), built with **Compose Multiplatform (`wasmJs`)** and Material 3.
- **Build System:** **JetBrains Kotlin Toolchain** (`./kotlin` / `kotlin.bat` wrapper, YAML-configured via `project.yaml` and `*/module.yaml`). Gradle was removed; do **not** run `gradle` or `./gradlew`.
- **Architecture:** Clean Architecture + MVI (`data` → `domain` → `presentation`) wired with **Koin**.

---

## 2. Quick Commands

Run from the repository root (`/Users/ranjan/Downloads/Articles/ranzn.github.io`):

| Purpose | Command | Notes |
| --- | --- | --- |
| Run local dev server | `./kotlin run` | Serves Wasm app on `http://127.0.0.1:8080` |
| Run on custom port | `./kotlin run --no-open-browser --port=8081` | Useful if `:8080` is occupied |
| Debug build | `./kotlin build` | Compiles `shared` and `webApp` (`wasmJs`) |
| Release build | `./kotlin build -v release` | Output: `build/tasks/_webApp_buildWasmJsAppWasmJsRelease` |

> **Port conflict tip:** If `./kotlin run` fails with `java.net.BindException: Address already in use`, either pass `--port=8081` or terminate the lingering process on `8080` (`lsof -ti :8080 | xargs kill`).

---

## 3. Repository Structure

```text
ranzn.github.io/
├── project.yaml                    # Declares modules: shared, webApp
├── libs.versions.toml              # Shared library versions & coordinates
├── kotlin / kotlin.bat             # JetBrains Kotlin Toolchain wrapper
├── .github/workflows/deploy.yml    # GitHub Pages release build & deploy (on push to main)
│
├── shared/
│   ├── module.yaml                 # kmp/lib targeting [wasmJs]; Compose resources package = com.ranjan.myportfolio.resources
│   ├── composeResources/
│   │   ├── drawable/               # SVGs & profile_pic.webp
│   │   └── values/strings.xml      # UI copy & labels (avoid hardcoded strings in composables)
│   └── src/
│       ├── App.kt                  # Root composable, theme, responsive breakpoints, scroll/hash sync
│       ├── di/AppModule.kt         # Koin modules: dataModule, domainModule, presentationModule -> appModule
│       ├── domain/                 # Pure models, repository/platform/navigation interfaces, use cases
│       ├── data/                   # PortfolioLocalDataSource (static data), ArticlesRepository (Medium RSS), mappers
│       ├── navigation/             # BrowserNavigationManager (#About..#Contact URL hash + popstate listener)
│       ├── platform/               # BrowserPlatformActions (links, mailto/tel, PDF download, document.title)
│       └── presentation/
│           ├── ui/                 # PortfolioViewModel, Contracts (State/Intent/Event), MainScreen, ProfileUi
│           ├── components/         # AnimatedBackground, CommonScreens, cards/, common/, navigation/, sections/
│           ├── navigation/         # SectionScrollMapper (LazyListState <-> NavigationSection)
│           ├── mappers/            # PortfolioUiMappers (titles, icons, ContactInfo -> action tiles)
│           ├── design/             # DesignSystem spacing, radii, elevation, layout max widths
│           ├── theme/              # PortfolioDarkColorScheme & PortfolioLightColorScheme
│           └── util/               # Modifier extensions (e.g., forwardScrollTo)
│
└── webApp/
    ├── module.yaml                 # wasm-js/app depending on //shared and $compose.ui
    ├── src/main.kt                 # startKoin { modules(appModule) }, removes #loading-splash, mounts ComposeViewport
    └── resources/
        ├── index.html              # Web shell + OpenGraph tags + {{kotlin.scripts}} placeholder
        ├── styles.css              # Global web styles & loading splash styling
        └── Prakash_Ranjan_KMP_Resume.pdf
```

---

## 4. Architecture & Data Flow

```mermaid
flowchart LR
    Local["PortfolioLocalDataSource"] --> Repo["PortfolioRepositoryImpl"]
    Remote["ArticlesRepository (Ktor and rss2json)"] --> Repo
    Repo --> UC["Use Cases"]
    UC --> VM["PortfolioViewModel (MVI)"]
    Nav["BrowserNavigationManager (URL Hash)"] <--> VM
    VM -->|Actions| Plat["BrowserPlatformActions (URL, PDF, Title)"]
    VM --> UI["App, MainContent, ProfileUi, Sections"]
```

- **Instant load + async Medium articles:** `PortfolioViewModel` initializes immediately with local overview data + featured articles from `PortfolioLocalDataSource`, then asynchronously fetches live Medium posts via `ArticlesRepository` (`api.rss2json.com`). If the remote feed fails, featured local articles stay visible.
- **Dependency Injection (`di/AppModule.kt`):** Koin `viewModelOf(::PortfolioViewModel)` is resolved in `App()` via `koinViewModel()`.
- **UI State (`Contracts.kt`):** `PortfolioUiState` (`portfolioState`, `selectedSection`, `isSidebarCollapsed`, `isDarkMode`, `isLoading`, `error`), `PortfolioIntent`, and `UiEvent.ScrollToSection`.

---

## 5. Responsive Layout & Navigation Behavior

Breakpoints in `shared/src/App.kt`:
- **`maxWidth >= 900.dp` (`showSidebar = true`):**
  - Renders `NavigationSidebar` (auto-collapses when `maxWidth < 1200.dp`), fixed `ProfileUi` card (`weight(0.38f)`), and scrollable `MainContent` (`isLargeContent` when `>= 1150.dp`).
  - `ProfileUi` shows **action-only icon tiles** (`Email`, `Phone`, `LinkedIn`, `Medium`, `GitHub`) and the `Download Resume` CTA; `Download Resume` hides with `AnimatedVisibility` when `NavigationSection.CONTACT` is visible in the viewport.
- **`maxWidth < 900.dp` (`hasEmbeddedProfile = true`):**
  - Renders `TopNavigationBar` (`isCompact = maxWidth < 640.dp`) and embeds `ProfileUi` as item `0` inside `MainContent`'s `LazyColumn`.
- **Section Scroll Sync:** `SectionScrollMapper` keeps `LazyListState` and URL hashes (`#About`, `#Skills`, `#Projects`, `#Experience`, `#Articles`, `#Education`, `#Contact`) synchronized in both directions.
  - **Important invariant:** Any structural change to the top-level items inside `MainContent`'s `LazyColumn` must stay aligned with `SectionScrollMapper.kt`.

---

## 6. Where to Edit Common Things

| Change Request | File(s) to Update |
| --- | --- |
| Update bio, skills, projects, experience, education, email/phone/links | `shared/src/data/source/PortfolioLocalDataSource.kt` |
| Update UI labels, headings, or strings | `shared/composeResources/values/strings.xml` |
| Add/replace SVG icons or images | `shared/composeResources/drawable/` (snake_case filenames for Compose Resources accessors) |
| Update resume PDF | Replace `webApp/resources/Prakash_Ranjan_KMP_Resume.pdf` (filename constant is `RESUME_FILE` in `PortfolioLocalDataSource.kt`) |
| Adjust responsive breakpoints or shell layout | `shared/src/App.kt` & `shared/src/presentation/ui/MainScreen.kt` |
| Add external URL / `mailto:` / `tel:` / download behavior | `shared/src/platform/BrowserPlatformActions.kt` |
| Update dependencies / Kotlin Toolchain libraries | `libs.versions.toml`, `shared/module.yaml`, `webApp/module.yaml` |

---

## 7. Build & UI Pitfalls to Avoid

1. **Gradle vs Kotlin Toolchain:** Old `.idea/` Gradle run configs fail because `composeApp/`, `settings.gradle.kts`, and `build.gradle.kts` no longer exist. Always build/run via `./kotlin`.
2. **Compose Wasm Koin/Lifecycle ABI:** `libs.versions.toml` pins `koin = "4.2.2"` alongside `androidx-lifecycle` (resolved by the toolchain's Compose BOM). Older Koin (`4.0.0`) causes a runtime `IrLinkageError` on `LocalViewModelStoreOwner$stable` in Wasm.
3. **`SubcomposeLayout` inside `IntrinsicSize`:** Never place `BoxWithConstraints` (or other `SubcomposeLayout`s) inside a `Row`/`Column` using `IntrinsicSize.Max` or `IntrinsicSize.Min` (for example, `ContactSection`'s 2-column rows) — it throws `IllegalStateException` at runtime. Use `Modifier.onSizeChanged` instead.
4. **Browser `mailto:` / `tel:` links:** `BrowserPlatformActions.openExternalUrl` intentionally routes `mailto:` and `tel:` through `window.location.href` (instead of `window.open(..., "_blank")`) so browsers don't leave blank tabs open.
5. **`webApp/resources/index.html` script tag:** Keep `{{kotlin.scripts}}` intact; the Kotlin Toolchain release/debug packager injects the generated Wasm/JS bootstrap scripts there.
