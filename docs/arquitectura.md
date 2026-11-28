# Arquitectura

## Dependencias de código

```mermaid
graph TD
    Android[app-android: Kotlin y Compose] --> Nucleo[nucleo: Kotlin Multiplatform]
    Servidor[servidor: JVM y Ktor] --> Nucleo
    Modulos[Módulos vivos: JS y JSON, futuros] --> API[API limitada, futura]
    API --> Nucleo
```

`nucleo` expone destinos Android y JVM. Su código común no depende de Android,
Compose ni Ktor. `app-android` y `servidor` consumen esa biblioteca y no dependen
entre sí. En esta entrega el núcleo solo describe el modo inicial local; el servidor
es una entrada de consola y el manifiesto Android no incluye una pantalla lanzable.
Compose y Ktor quedan preparados como dependencias para las fases correspondientes.

## Diseño previsto

| Capa | Tecnología prevista | Estado hasta PR-007 |
|---|---|---|
| Núcleo compartido | Kotlin Multiplatform | Destinos Android/JVM y pruebas comunes |
| Android | Kotlin y Jetpack Compose | Módulo y compilador configurados |
| Taller PC | Ktor y Docker | Módulo JVM; Docker desde PR-010 |
| Inferencia | llama.cpp / Ollama | Desde PR-015 |
| Almacenamiento | SQLDelight, SQLCipher y sqlite-vec | Desde PR-031 |
| Módulos vivos | QuickJS, JS y pantallas JSON | Desde PR-093 |
| Entrenamiento | Python y Unsloth | Desde PR-141 |

## Límites que debe preservar la implementación futura

- El núcleo conserva permisos, bitácora, respaldo, memoria y guardián de cambios.
- Los módulos usan una API explícita: leer, proponer registros y calcular.
- Las anulaciones requieren motivo; no se expone borrado físico a los módulos.
- Las pruebas de módulos usan datos ficticios y cuotas de recursos.
- Un fallo de inicio debe permitir modo seguro y reversión.
- La semilla general y los perfiles de rubro se separan de los datos del negocio.
- Los respaldos viajan cifrados a USB/SD o a una PC propia por red local.

Estos límites son requisitos documentados; todavía no son garantías implementadas
por la fundación. La base no abre conexiones ni incluye modelos o datos privados.
