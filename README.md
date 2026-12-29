# Weather

![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.13.0-4285F4?style=flat-square)
![Android](https://img.shields.io/badge/Android-API%2037.1-3DDC84?style=flat-square&logo=android&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-9.9.4-02303A?style=flat-square&logo=gradle)
![License](https://img.shields.io/badge/License-MIT-black?style=flat-square)
![Status](https://img.shields.io/badge/Status-Finalizado-black?style=flat-square)

> **Estado del proyecto: FINALIZADO**
>
> Weather ha concluido su desarrollo con la versión **v1.0.0**. El proyecto ya
> **no se encuentra en desarrollo activo** y no recibirá nuevas funcionalidades
> ni mantenimiento continuo. El código y los binarios se conservan como
> referencia de la versión final.

Aplicación meteorológica multiplataforma construida con **Kotlin Multiplatform**
y **Compose Multiplatform**. Consulta el clima actual de una ciudad mediante la
API de OpenWeather y ofrece una interfaz monocromática, minimalista y adaptativa
para Android, iOS, escritorio JVM y web WASM.

## Capturas

| Pantalla principal | Buscador de ciudad | Resultado de búsqueda |
| :---: | :---: | :---: |
| <img src="docs/screenshots/01-main.png" width="260" alt="Pantalla principal de Weather"> | <img src="docs/screenshots/02-city-search.png" width="260" alt="Buscador de ciudad"> | <img src="docs/screenshots/03-search-result.png" width="260" alt="Clima de Madrid"> |

Capturas tomadas en Android (emulador API 37, 1080×2400).

## Características

- Consulta del clima actual de cualquier ciudad mediante la API de OpenWeather.
- Cambio de ciudad mediante un buscador minimalista al tocar la ciudad actual.
- Reloj y fecha locales actualizados cada segundo según la zona horaria de la ciudad.
- Interfaz minimalista en blanco y negro, con tema monocromático y soporte AMOLED.
- Layouts adaptativos: diseño vertical para móviles y diseño 16:9 para pantallas anchas.
- Arquitectura Clean Architecture organizada por feature, con MVI en presentación.
- Lógica compartida entre Android, iOS, Desktop JVM y Web WASM.
- Inyección de dependencias con Koin.
- Cliente HTTP multiplataforma con Ktor.

## Stack tecnológico

| Área | Tecnología | Versión |
| --- | --- | --- |
| Lenguaje | Kotlin Multiplatform | 2.5.0 |
| UI | Compose Multiplatform | 1.13.0 |
| Android | Android Gradle Plugin | 9.5.3 |
| Build | Gradle | 9.9.4 |
| Android SDK | compileSdk / targetSdk / minSdk | 37.1 / 37 / 24 |
| HTTP | Ktor Client | 3.6.3 |
| DI | Koin | 4.2.2 |
| Serialización | kotlinx-serialization-json | 1.13.0 |
| Fechas | kotlinx-datetime | 0.9.1 |
| Coroutines | kotlinx-coroutines | 1.11.0 |
| Navegación | Navigation Compose Multiplatform | 2.10.0 |
| Tema dinámico | MaterialKolor | 5.0.1 |
| Dimensiones responsivas | sdp-ssp | 1.0.7 |

## Arquitectura

El proyecto sigue **Clean Architecture** por features y **MVI** en la capa de
presentación. Cada feature separa sus responsabilidades en tres capas:

- **data**: fuentes remotas, DTOs, mappers e implementaciones de repositorios.
- **domain**: modelos, interfaces de repositorios y casos de uso.
- **presentation**: UI y elementos MVI (`state`, `intent`, `effect`, `components`,
  `layouts`, `previews` y tokens visuales).

El `ViewModel` depende exclusivamente de casos de uso y expone un estado
unidireccional. Cada archivo contiene una única clase, interfaz, objeto o
componente.

### Estructura del proyecto

```text
Weather/
├── androidApp/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── kotlin/org/christophertwo/weather/
│       │   ├── Application.kt
│       │   ├── MainActivity.kt
│       │   └── preview/AppAndroidPreview.kt
│       └── res/
├── composeApp/
│   ├── build.gradle.kts
│   └── src/
│       ├── commonMain/kotlin/org/christophertwo/weather/
│       │   ├── App.kt
│       │   ├── core/navigation/RoutesApp.kt
│       │   ├── di/
│       │   │   ├── DataModule.kt
│       │   │   ├── DomainModule.kt
│       │   │   └── ViewModelModule.kt
│       │   ├── presentation/
│       │   │   ├── navigation/NavigationApp.kt
│       │   │   └── theme/
│       │   │       ├── WeatherTheme.kt
│       │   │       └── WeatherTypography.kt
│       │   └── features/weather/
│       │       ├── data/
│       │       │   ├── remote/
│       │       │   │   ├── HttpClientFactory.kt
│       │       │   │   ├── OpenWeatherApi.kt
│       │       │   │   ├── dto/
│       │       │   │   └── mapper/WeatherResponseMapper.kt
│       │       │   └── repository/WeatherRepositoryImpl.kt
│       │       ├── domain/
│       │       │   ├── model/Weather.kt
│       │       │   ├── repository/WeatherRepository.kt
│       │       │   └── usecase/FetchWeatherUseCase.kt
│       │       └── presentation/main/
│       │           ├── MainScreen.kt
│       │           ├── MainViewModel.kt
│       │           ├── state/
│       │           ├── intent/
│       │           ├── effect/
│       │           ├── components/
│       │           ├── layouts/
│       │           ├── previews/
│       │           └── style/
│       ├── commonTest/
│       ├── iosMain/
│       ├── jvmMain/
│       └── wasmJsMain/
├── iosApp/
├── docs/screenshots/          # Capturas de la app para la documentación
├── gradle/libs.versions.toml
├── gradle/wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── CHANGELOG.md
├── CONTRIBUTING.md
└── LICENSE
```

## Requisitos

- **JDK 17 o superior** (el proyecto se compiló con JDK 25).
- **Android SDK Platform 37.1** y Build Tools 36+ para compilar Android.
- **Xcode** en macOS para compilar y ejecutar el target iOS.
- **Node.js/Yarn** gestionados automáticamente por Gradle para el target WASM.
- No se necesita instalar Gradle: se usa el wrapper del repositorio.

## Configuración

### API Key de OpenWeather

La aplicación utiliza una API key de OpenWeather configurada en:

```text
composeApp/src/commonMain/kotlin/org/christophertwo/weather/features/weather/data/remote/OpenWeatherApi.kt
```

Si haces un fork o reutilizas el proyecto, reemplaza esa clave por una propia
obtenida en [openweathermap.org](https://openweathermap.org/).

## Compilar y ejecutar

Todos los comandos se ejecutan desde la raíz del proyecto.

### Android

```bash
# APK de debug
./gradlew :androidApp:assembleDebug

# APK de release
./gradlew :androidApp:assembleRelease
```

El APK de debug queda en `androidApp/build/outputs/apk/debug/androidApp-debug.apk`.
También puedes abrir el proyecto en Android Studio y ejecutar la configuración `androidApp`.

### Desktop JVM

```bash
# Ejecutar la aplicación
./gradlew :composeApp:run

# Generar el paquete nativo del sistema actual
./gradlew :composeApp:packageDistributionForCurrentOS

# Generar un JAR ejecutable para el sistema actual
./gradlew :composeApp:packageUberJarForCurrentOS
```

### Web WASM

```bash
# Servidor de desarrollo
./gradlew :composeApp:wasmJsBrowserDevelopmentRun

# Build de producción
./gradlew :composeApp:wasmJsBrowserDistribution
```

La salida de producción queda en `composeApp/build/dist/wasmJs/productionExecutable/`.

### iOS

Abre `iosApp/iosApp.xcodeproj` en Xcode desde macOS y ejecuta el esquema de la app.
El framework compartido se genera mediante la tarea de Gradle
`:composeApp:embedAndSignAppleFrameworkForXcode`.

## Pruebas

```bash
./gradlew :composeApp:jvmTest :composeApp:testAndroidHostTest
```

## Releases

La versión final está publicada en
[GitHub Releases — v1.0.0](https://github.com/christopher-two/Weather/releases/tag/v1.0.0).

| Plataforma | Artefacto |
| --- | --- |
| Android | `Weather-v1.0.0-android.apk` (APK release firmado) |
| Linux (Debian/Ubuntu) | `Weather-v1.0.0-linux-amd64.deb` |
| Linux portable | `Weather-v1.0.0-linux-x64.tar.gz` (incluye runtime) |
| Desktop JVM | `Weather-v1.0.0-desktop.jar` |
| Web WASM | `Weather-v1.0.0-web.zip` (sitio estático) |

> El target iOS requiere macOS/Xcode para su compilación y distribución; el
> código fuente correspondiente está incluido en el repositorio.

## Estado y soporte

- **Versión final:** v1.0.0 (28 de diciembre de 2026).
- **Desarrollo activo:** finalizado.
- **Nuevas funcionalidades:** no planificadas.
- **Mantenimiento:** no activo. El repositorio se conserva como archivo del proyecto.

## Licencia

Este proyecto se distribuye bajo la licencia **MIT**. Consulta el archivo
[LICENSE](LICENSE) para más detalles.

## Autor

- **christopher-two** — [github.com/christopher-two](https://github.com/christopher-two)

## Créditos

- [OpenWeather](https://openweathermap.org/) por el servicio de datos meteorológicos.
- [JetBrains](https://www.jetbrains.com/) por Kotlin y Compose Multiplatform.
- A las comunidades y autores de Ktor, Koin, MaterialKolor, sdp-ssp y
  Font Awesome Icons para Compose.
