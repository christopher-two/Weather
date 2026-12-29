# Changelog

Todos los cambios relevantes de Weather se documentan en este archivo.

El proyecto llegó a su versión final estable **v1.0.0** el 28 de diciembre de 2026
y no tiene desarrollo activo posterior.

## [1.0.0] - 2026-12-28

### Añadido

- Consulta del clima actual mediante la API de OpenWeather.
- Reloj y fecha locales sincronizados con la zona horaria de la ciudad consultada.
- Buscador minimalista de ciudad al tocar la ciudad actual, con soporte para
  teclado físico y móvil.
- Diseño monocromático blanco y negro con layouts adaptativos para vertical y 16:9.
- Arquitectura Clean Architecture organizada por feature (`weather`) con MVI en presentación.
- Inyección de dependencias con Koin.
- Cliente HTTP multiplataforma con Ktor.
- Targets Android, iOS, Desktop JVM y Web WASM.
- Documentación del proyecto, licencia MIT y política de contribución.

### Cambiado

- Actualización completa del stack a Gradle 9.9.4, Android Gradle Plugin 9.5.3,
  Kotlin 2.5.0 y Compose Multiplatform 1.13.0.
- Migración al plugin `com.android.kotlin.multiplatform.library` y separación del
  módulo `androidApp`.
- Actualización de dependencias AndroidX, Lifecycle, Navigation, Ktor, Koin,
  Coroutines, kotlinx-datetime, kotlinx-serialization, MaterialKolor y sdp-ssp.
- Migración a las APIs actuales de Compose y kotlinx-datetime sin warnings de compilación.

### Corregido

- Arranque de la aplicación de escritorio esperando una dimensión válida de ventana
  antes de renderizar, evitando el error de `lineHeight` con `sdp-ssp`.

### Publicación

- Release final **v1.0.0** con APK Android firmado, distribución Linux (`.deb`,
  app portable y JAR de escritorio) y bundle web WASM.
- Capturas de pantalla reales de Android incluidas en el README.
