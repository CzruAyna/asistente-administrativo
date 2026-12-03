# Desarrollo y comprobaciones

## Versiones fijadas

JDK 17, Gradle 8.10.2, Kotlin 2.1.21, Android Gradle Plugin 8.7.2, Android SDK 35,
Build Tools 34.0.0, Compose UI 1.7.8 y Ktor 3.1.3. Las versiones se fijan para que
la base sea reproducible; no se resuelven versiones dinámicas.

La combinación Kotlin/Gradle/AGP se contrastó con la
[tabla de compatibilidad de Kotlin](https://kotlinlang.org/docs/multiplatform/multiplatform-compatibility-guide.html).
Los requisitos JDK/SDK corresponden a la
[documentación de AGP 8.7](https://developer.android.com/build/releases/agp-8-7-0-release-notes).

## Entorno local

1. Instala JDK 17 y las herramientas oficiales de Android Studio o Android SDK.
2. Desde SDK Manager instala Android SDK Platform 35 y Build Tools 34.0.0.
3. Configura `JAVA_HOME` y `ANDROID_HOME`. Alternativamente crea `local.properties`
   con `sdk.dir=C:/ruta/al/sdk`; este archivo permanece fuera de Git.
4. Ejecuta `gradlew.bat build` en PowerShell o `./gradlew build` en Linux/macOS.

El wrapper descarga Gradle y verifica su SHA-256. La primera resolución de
herramientas necesita internet. No hace falta descargar modelos, instalar Docker
ni proporcionar datos del negocio para esta entrega.

## Tareas

| Comando Gradle | Resultado |
|---|---|
| `build` | Compila los tres módulos, ejecuta pruebas y análisis asociados |
| `:nucleo:jvmTest` | Ejecuta en JVM las pruebas comunes del núcleo |
| `:app-android:assembleDebug` | Genera un APK base sin pantalla de inicio |
| `:servidor:run` | Muestra el estado inicial; no inicia un servidor de red |
| `calidad` | ktlint en fuentes y scripts Gradle; detekt en todas las fuentes Kotlin |
| `ktlintFormat` | Aplica el formato Kotlin configurado |

Los reportes están en `build/reports/` de la raíz y de cada módulo. Las pruebas
JVM comunes se consultan en `nucleo/build/reports/tests/jvmTest/`.
La pantalla de bienvenida se implementará en PR-012; un APK base compilado no
significa que la app ya sea utilizable.

## GitHub Actions y protección

Los cambios nuevos se proponen directamente hacia `main`. El flujo también conserva
compatibilidad con la rama `desarrollo` existente, sin exigir pasar por ella.
Los controles requeridos son `compilacion-y-pruebas` y `calidad-codigo`.
Se fusiona en cuanto el cambio autorizado sea compatible y pasen ambos controles;
la rama temporal se retira tras integrar todo su contenido.
Las protecciones se deben comprobar en GitHub: exigir PR, ambos controles,
actualización de rama y prohibir force push y eliminación. No se añaden permisos
de escritura al flujo. No se usa `pull_request_target` para ejecutar código del PR.

Consulta [avance.md](avance.md) para distinguir configuración escrita, pruebas
realmente ejecutadas y acciones remotas pendientes.
