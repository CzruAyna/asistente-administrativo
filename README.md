# Asistente Administrativo

Asistente de inteligencia artificial **local y privado** para administrar negocios
pequeños, empezando por una cafetería de especialidad. El objetivo es funcionar
en Android sin internet, calcular costos y ganancias internas, y crear módulos
reversibles para mejorar sus herramientas.

## Estado

En desarrollo. Esta entrega prepara la fundación del repositorio hasta PR-007.
Todavía no incluye chat con IA, pantallas de uso diario ni datos del negocio.

Consulta el [plan completo](docs/plan.md), la [guía de documentación](docs/README.md)
y el [estado de la entrega](docs/avance.md).

## Objetivos

- IA local en tablet Android de 4–8 GB de RAM.
- Registro mediante chat, voz, fotos y Excel.
- Recetas flexibles y costo real por preparación.
- Módulos JavaScript con pantallas JSON y pruebas aisladas.
- Respaldos cifrados sin hosting y réplica a otros negocios sin datos privados.

## Estructura

| Carpeta | Responsabilidad |
|---|---|
| `nucleo/` | Lógica compartida Kotlin Multiplatform para Android y JVM |
| `app-android/` | Aplicación Android; Compose preparado para fases posteriores |
| `servidor/` | Base JVM del taller para PC; Ktor como dependencia |
| `modulos-base/` | Futuras herramientas de referencia |
| `conocimiento/` | Documentos generales, sin datos del negocio |
| `evaluaciones/` | Futuras evaluaciones de la IA |
| `taller/` | Futuro entrenamiento local en PC |
| `docs/` | Visión, arquitectura, glosario, plan y desarrollo |

## Preparar el entorno

Se requieren JDK 17 y Android SDK con plataforma 35 y Build Tools 34.0.0.
Configura `ANDROID_HOME` o un archivo local `local.properties` con `sdk.dir`.
Gradle se descarga mediante el wrapper incluido; la primera compilación requiere
internet para las herramientas y dependencias. Esto es independiente del futuro
funcionamiento sin internet del asistente.

En PowerShell:

```powershell
.\gradlew.bat build
.\gradlew.bat calidad
```

En Linux o macOS:

```sh
./gradlew build
./gradlew calidad
```

La [guía de desarrollo](docs/desarrollo.md) explica requisitos, tareas y reportes.
Lee [CONTRIBUIR.md](CONTRIBUIR.md) antes de proponer cambios.

## Privacidad

No se incorporan bases de datos, modelos, respaldos, claves ni semillas del negocio
al repositorio. Los ejemplos de pruebas deben ser ficticios.

## Licencia

Propietaria, todos los derechos reservados a CzruAyna. Ver [LICENCIA](LICENCIA).
La visibilidad del código no concede autorización de uso.
