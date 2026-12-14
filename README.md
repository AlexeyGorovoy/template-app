# TemplateApp

A multi-module Android app starter for practical test assignments and small projects. 

It ships two small sample features, a repository list and a repository detail screen on GitHub's public API, each built through the full stack. 

When an assignment arrives, reshape them into its screens.

## Stack
- Kotlin
- Jetpack Compose with Material3
- Navigation 3
- Hilt (KSP)
- Retrofit + OkHttp + kotlinx.serialization
- Room 3
- Coil
- Timber
- Tests use JUnit 4, kotlinx-coroutines-test, Turbine and hand-written fakes.

## Commands

| Task | Command |
| --- | --- |
| Build the debug app | `./gradlew assembleDebug` |
| Install on a connected device | `./gradlew :app:installDebug` |
| Unit tests, all modules | `./gradlew testDebugUnitTest` |
| Compose UI tests (device or emulator) | `./gradlew connectedDebugAndroidTest` |

## Module layout

```
app                       Application, MainActivity, back stack and NavDisplay
build-logic               Convention plugins shared by every module

core/common               Coroutine dispatcher qualifiers, Timber
core/network              Retrofit, OkHttp, JSON config, base URL
core/database             Room database, entities, DAOs
core/designsystem         Theme, shared composables
core/testing              MainDispatcherRule and the unit-test toolkit

feature/repolist/api      Route key of the list screen, shared data classes
feature/repolist/impl     List screen: MVI, use case, repository with Room cache

feature/repodetail/api    Route key of the detail screen, shared data classes
feature/repodetail/impl   Detail screen: single StateFlow, assisted injection
```

Rules:
- Core modules never depend on features.
- An `api` module holds route keys and other classes visible to other modules. 
- An `impl` contains the rest of the modules classes, unless they have an explicit reason to be visible via `api`.
- A feature's `impl` never depends on another feature's `impl`, they meet only in `:app`.


## Where each pattern lives

| Pattern | Look at |
| --- | --- |
| MVI: state, intents, reducer | `feature/repolist/impl/.../ui/RepoListContract.kt`, `RepoListViewModel.kt` |
| Single `StateFlow<UiState>` | `feature/repodetail/impl/.../ui/RepoDetailViewModel.kt` |
| ViewModel parameter by assisted injection | `RepoDetailViewModel.kt`, `navigation/RepoDetailEntry.kt` |
| `Screen` / `Content` split with previews | `RepoListScreen.kt`, `RepoDetailScreen.kt` |
|One-time events modelled as state|`RepoListContract.kt`, `RepoListScreen.kt`|
|One-time events through a Channel|`RepoDetailViewModel.kt`, `RepoDetailScreen.kt`|
| Repository interface bound with `@Binds` | `di/RepoListModule.kt`, `di/RepoDetailModule.kt` |
| Use case | `feature/repolist/impl/.../domain/ObserveReposByStarsUseCase.kt` |
| Room cache as source of truth | `data/RepoListRepositoryImpl.kt`, `core/database` |
| Navigation wiring | `app/.../navigation/TemplateAppNavigation.kt` |
| ViewModel unit test with a fake | `RepoListViewModelTest.kt`, `RepoDetailViewModelTest.kt` |
| Compose UI test | `feature/repodetail/impl/src/androidTest/.../RepoDetailContentTest.kt` |

## Conventions
- **One-time events:** use state when the message must not be missed; use a `Channel` when losing it is harmless.
- **Errors:** repositories throw; ViewModels catch and turn them into UI state. Generic catch and runCatching are only allowed when CancellationException is explicitly re-thrown. (better enforced with detekt?)
- **DTOs**: entities and domain models declare only the fields a screen uses. The Json config ignores unknown keys.
- **Navigation:** features expose one entry function and report user actions through callbacks; only `:app` touches the back stack when connecting features together.
- **Logging:** Timber everywhere, never `android.util.Log`.

## Adding a feature
1. Create `feature/<name>/api` and apply `libs.plugins.templateapp.feature.api`;
2. Create `feature/<name>/impl` and apply `libs.plugins.templateapp.feature.impl`;
3. Add both to `settings.gradle.kts`, and set a `namespace` in each;
4. The `impl` module depends on own `api`, `core` modules that it actually uses and other `api` modules needed for navigation;
5. Navigation: `api` declares a route key implementing `NavKey`; `impl` adds an extension entry function; 
6. In `:app`, add both modules to `app/build.gradle.kts` and call the entry function in `TemplateAppNavigation.kt`, wiring its callbacks to the back stack.

// note - in real repo adding a feature should probably be a Claude skill?
