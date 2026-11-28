# Cómo contribuir

El proyecto tiene licencia propietaria. Antes de reutilizar o distribuir contenido,
solicita permiso a CzruAyna. Proponer un cambio no modifica la licencia existente.

## Flujo de ramas

- `main`: versión estable; recibe PR desde `desarrollo` al cerrar hitos.
- `desarrollo`: integración de los PR del plan.
- `funcion/<nombre>`: una funcionalidad por PR.
- `arreglo/<nombre>`: correcciones.
- `experimento/<nombre>`: pruebas que pueden descartarse.
- `version/<x.y>`: preparación de lanzamientos futuros.
- `asistente/<nombre>`: propuestas del taller en fases avanzadas.

PR-001 es el único commit inicial directo a `main`. Los demás cambios se proponen
hacia `desarrollo`; las ramas protegidas deben exigir PR y CI satisfactorio.
No se exige una aprobación externa al único propietario para evitar bloquear
su trabajo individual. CODEOWNERS identifica al responsable de revisión.

```sh
git switch desarrollo
git pull --ff-only
git switch -c funcion/nombre-del-pr
# Realiza un PR del plan y sus comprobaciones.
git add ruta/del/archivo
git commit -m "func: agrega una capacidad concreta"
git push -u origin funcion/nombre-del-pr
```

Abre el PR hacia `desarrollo` y completa la plantilla. No fuerces el historial.

## Idioma y estilo

Usa español para nombres propios del proyecto, variables, funciones, comentarios,
ramas, commits y documentación. Conserva identificadores y nombres obligatorios
de las herramientas, como `build.gradle.kts`, `main`, `commonMain`, `src` y APIs
externas. Los paquetes usan minúsculas sin tildes; clases en PascalCase y funciones
en camelCase. Usa UTF-8, LF y cuatro espacios en Kotlin.

Prefijos de commit: `func:`, `arreglo:`, `docs:`, `pruebas:`, `estilo:`,
`refactor:` y `tareas:`. Describe el resultado y menciona el PR del plan.

## Comprobaciones

```sh
./gradlew build
./gradlew calidad
```

En Windows usa `gradlew.bat`. Para formatear: `./gradlew ktlintFormat`.
`ktlint` verifica estilo y `detekt` analiza complejidad y problemas de código;
ambos son obligatorios en CI. No agregues exclusiones para ocultar errores.

Prueba comportamiento relevante con datos ficticios, incluidos errores y límites
cuando corresponda. No añadas pruebas que solo repitan texto de la implementación.
Las fuentes comunes del núcleo no deben depender de Android, Compose o Ktor.

## Privacidad y alcance

No subas datos, fotos del negocio, bases, respaldos, semillas, modelos, credenciales
ni archivos locales. Revisa `git diff --cached` antes de cada commit.
No amplíes el alcance del PR ni implementes fases posteriores sin solicitarlo.
Consulta [el plan](docs/plan.md) y [la arquitectura](docs/arquitectura.md).
