# Weather — Aplicación Kotlin Multiplatform

Aplicación de ejemplo escrita en Kotlin Multiplatform y Compose Multiplatform que muestra datos meteorológicos obtenidos desde la API de OpenWeather. El proyecto incluye targets para Android, iOS, Web (WASM) y Desktop (JVM) y está organizado para compartir lógica de dominio y UI con Compose.

Características principales
- Consulta del clima actual de una ubicación usando la API de OpenWeather.
- Cambio de ciudad mediante un buscador minimalista al tocar la ciudad actual.
- UI construida con Compose Multiplatform (reutilizable entre targets).
- Arquitectura limpia con capas de dominio, repositorio y presentación.
- Inyección de dependencias con Koin.
- Cliente HTTP multiplataforma con Ktor.

Stack tecnológico
- Lenguaje: Kotlin Multiplatform (Kotlin/MPP)
- UI: Compose Multiplatform
- HTTP: Ktor client
- DI: Koin
- Build: Gradle 9.9, Android Gradle Plugin 9.5, Kotlin 2.5
- Targets: Android, iOS (SwiftUI host), Desktop (JVM), Web (WASM)

Estructura relevante del proyecto
- composeApp/src/commonMain/kotlin/org/christophertwo/weather
  - App.kt — punto de entrada multiplataforma (Composable)
  - core/navigation — rutas de navegación
  - di/ — módulos de Koin (DataModule, DomainModule, ViewModelModule)
  - features/weather/
    - data/remote — API de OpenWeather, DTOs, mapper y cliente HTTP
    - data/repository — implementación de WeatherRepository
    - domain/model, domain/repository, domain/usecase — modelo, contrato y caso de uso
    - presentation/main — pantalla MVI (state, intent, effect, components, layouts, previews y style)
- androidApp — módulo de aplicación Android con MainActivity, Application y recursos (manifest, iconos, temas)
- composeApp — módulo compartido Kotlin Multiplatform (targets Android, iOS, JVM y WASM)
- iosApp — proyecto iOS con entrypoint Swift/SwiftUI que aloja el composable para iOS
- composeApp/src/jvmMain / wasmJsMain — entradas para Desktop y Web

Configuración necesaria
1) API Key de OpenWeather
   - Obtén una API Key en https://openweathermap.org/.
   - Para ejecutar en local, exporta la variable de entorno OPENWEATHER_API_KEY o agrégala en tu archivo local seguro (local.properties) según prefieras.

   Ejemplo (Linux/macOS):
   export OPENWEATHER_API_KEY=tu_api_key_aqui

   También puedes exportarla justo al ejecutar Gradle:
   OPENWEATHER_API_KEY=tu_api_key_aqui ./gradlew :androidApp:assembleDebug

2) Configuración adicional
   - Asegúrate de tener JDK 17+ (AGP 9 lo requiere) y Android SDK (compileSdk 37.1) si vas a compilar para Android.
   - Para iOS, abre el workspace/ carpeta iosApp en Xcode desde macOS.

Compilar y ejecutar
Desde la raíz del proyecto (usa el wrapper incluido):

- Android (ensamblar APK de debug):
  ./gradlew :androidApp:assembleDebug

  Ejecuta desde Android Studio o instala el APK en un emulador/dispositivo.

- Desktop (JVM):
  ./gradlew :composeApp:run

- Web (WASM) — modo desarrollo (servidor web local):
  ./gradlew :composeApp:wasmJsBrowserDevelopmentRun

- iOS:
  - Abre iosApp/iosApp.xcodeproj o iosApp/ en Xcode y ejecuta la app en un simulador o dispositivo.
  - Alternativamente, usa las tareas de Gradle para generar frameworks si lo prefieres.

Notas de arquitectura y desarrollo
- Inyección: Los módulos Koin están en composeApp/src/commonMain/kotlin/org/christophertwo/weather/di.
  Se inicializa en App.kt para ambientes de desarrollo.
- Arquitectura: organización por feature (`weather`) con capas `data`, `domain` y `presentation`; la UI sigue MVI con `MainState`, `MainIntent` y `MainEffect`.
- Repositorio: WeatherRepositoryImpl (capa data) implementa WeatherRepository (capa domain) y transforma DTOs a modelos de dominio.
- Usecases: FetchWeatherUseCase representa la lógica de negocio para obtener el clima.
- ViewModel: MainViewModel depende del caso de uso, expone estado y procesa intents.
- HTTP: HttpClientProvider centraliza la configuración del cliente Ktor (timeouts, logging, motores según target).

Pruebas
- Hay pruebas comunes en composeApp/src/commonTest. Ejecuta:
  ./gradlew :composeApp:jvmTest :composeApp:testAndroidHostTest

Contribuir
- Abrir issues para reportar bugs o proponer mejoras.
- Crear ramas temáticas y enviar pull requests con descripciones claras.
- Mantener la retrocompatibilidad en los módulos compartidos cuando sea posible.

Licencia
- Añade la licencia que prefieras en el archivo LICENSE en la raíz del repositorio.

Contacto
- Este repositorio contiene el código de la app Weather. Para dudas internas del proyecto, revisa los comentarios en los archivos bajo composeApp/src/commonMain/kotlin/org/christophertwo/weather.


(README generado automáticamente — editar según preferencias y añadir capturas, badge de CI, y la licencia si corresponde.)
