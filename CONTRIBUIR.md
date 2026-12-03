# Cómo contribuir

El proyecto tiene licencia propietaria. Antes de reutilizar o distribuir contenido,
solicita permiso a CzruAyna. Proponer un cambio no modifica la licencia existente.

## Flujo mínimo de ramas

`main` es el destino habitual de los cambios y contiene el proyecto integrado.
Las protecciones de GitHub exigen una solicitud de cambio y CI satisfactorio.

1. Parte de `main` actualizado y reutiliza una rama de trabajo adecuada cuando exista.
   Si hace falta crear una, usa una única rama temporal con nombre descriptivo.
2. Abre el PR directamente hacia `main`. Agrupa cambios relacionados en una unidad
   coherente; no hace falta una rama o un PR por cada fila del plan.
3. Verifica compatibilidad con `main`, ausencia de conflictos y problemas bloqueantes,
   y que pasen los controles requeridos de compilación, pruebas y calidad.
4. Fusiona en cuanto se cumplan esas condiciones dentro del alcance autorizado.
   No esperes al cierre de un hito ni a una aprobación rutinaria adicional del usuario.
5. Elimina la rama temporal después de integrar todo su contenido y vuelve a `main`.
   Conserva el historial y no elimines trabajo pendiente ni ramas protegidas.

La rama protegida `desarrollo` se conserva del flujo anterior. No es un paso
obligatorio para integrar cambios nuevos ni justifica crear ramas adicionales.
CODEOWNERS identifica al responsable; no se exige la aprobación de otra persona
al único propietario.

```sh
git switch main
git pull --ff-only
# Reutiliza una rama adecuada; crea esta solo si hace falta.
git switch -c arreglo/nombre-descriptivo
# Implementa y comprueba el cambio autorizado.
git add ruta/del/archivo
git commit -m "arreglo: describe el resultado concreto"
git push -u origin arreglo/nombre-descriptivo
# Abre hacia main, integra cuando pasen los controles y retira la rama temporal.
```

No fuerces el historial ni debilites las protecciones para acelerar una fusión.

## Títulos y descripciones de PR

Describe el problema, el comportamiento resultante y la validación con lenguaje
natural en español. Los códigos internos de la hoja de ruta no aparecen en el
título ni en la descripción. Tampoco se añaden a commits nuevos.

Ejemplo de título: `Agrega controles de calidad de Kotlin`.
Ejemplo de descripción: `Verifica el formato y el análisis estático de los módulos.
La compilación, las pruebas y los controles de calidad pasan en CI.`

La numeración que GitHub asigna al PR es suficiente. Los identificadores del plan
pueden seguir usándose dentro de la hoja de ruta para localizar tareas, sin copiarse
al texto público del PR. La plantilla pide solo información útil para revisar el cambio.

## Idioma y estilo

Usa español para nombres propios del proyecto, variables, funciones, comentarios,
ramas, commits y documentación. Conserva identificadores y nombres obligatorios
de las herramientas, como `build.gradle.kts`, `main`, `commonMain`, `src` y APIs
externas. Los paquetes usan minúsculas sin tildes; clases en PascalCase y funciones
en camelCase. Usa UTF-8, LF y cuatro espacios en Kotlin.

Prefijos de commit: `func:`, `arreglo:`, `docs:`, `pruebas:`, `estilo:`,
`refactor:` y `tareas:`. Describe el resultado concreto.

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

## Privacidad, alcance y precedencia

No subas datos, fotos del negocio, bases, respaldos, semillas, modelos, credenciales
ni archivos locales. Revisa `git diff --cached` antes de cada commit.
No amplíes el alcance del cambio ni implementes fases posteriores sin solicitarlo.
Consulta [el plan técnico](docs/plan.md) y [la arquitectura](docs/arquitectura.md).
El flujo de esta guía y [AGENTS.md](AGENTS.md) sustituye la estrategia antigua de
ramas y títulos de PR propuesta en el plan.
