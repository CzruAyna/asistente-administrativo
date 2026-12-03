# Estado de la entrega inicial

Alcance autorizado: PR-001 a PR-007 del plan, confirmado el 28 de noviembre de 2026.

| PR | Entrega | Comprobación |
|---|---|---|
| 001 | README, LICENCIA, .gitignore y .editorconfig | Publicados en main; 14 rutas privadas de muestra ignoradas |
| 002 | Visión, arquitectura, glosario y plan completo | Plan original conservado y documentación enlazada |
| 003 | Plantillas de PR, error, mejora y módulo; CODEOWNERS | Publicadas en GitHub |
| 004 | CONTRIBUIR.md | Ramas, commits, estilo y límites documentados |
| 005 | Gradle KMP: núcleo Android/JVM, app Android y servidor JVM | Núcleo y servidor compilados localmente; una prueba común pasó |
| 006 | GitHub Actions de compilación y pruebas | Compilación Android, JVM y pruebas mediante el flujo de CI |
| 007 | ktlint, detekt y tarea calidad | Calidad local correcta; ambos verificadores rechazan errores intencionales |

## Validación local ejecutada

- Wrapper oficial de Gradle verificado por SHA-256.
- `gradlew.bat calidad :nucleo:jvmTest :servidor:build --offline --no-daemon --console=plain`:
  terminó correctamente con código de salida 0.
- Prueba negativa de calidad: un archivo temporal con formato incorrecto y una
  función demasiado larga hizo fallar ktlint y detekt. Se retiró el archivo y se
  repitió satisfactoriamente la validación del código limpio.
- XML, catálogo TOML y enlaces locales de documentación comprobados.
- Exclusiones de datos, bases, respaldos, modelos, semillas y claves comprobadas
  con rutas ficticias, sin crear ni publicar datos del negocio.

El SDK Android no está instalado en esta PC. La compilación Android completa se
verifica en [GitHub Actions](https://github.com/CzruAyna/asistente-administrativo/actions).
Los resultados remotos vigentes se consultan allí y en los controles de cada PR.

## Repositorio y ramas

Repositorio público autorizado: https://github.com/CzruAyna/asistente-administrativo

`main` contiene la entrega inicial completa y es la rama predeterminada.
El [PR de integración](https://github.com/CzruAyna/asistente-administrativo/pull/7)
conservó el historial de los cambios iniciales.

El flujo vigente está en [CONTRIBUIR.md](../CONTRIBUIR.md) y
[AGENTS.md](../AGENTS.md): cambios directamente hacia `main`, una sola rama temporal
cuando sea necesaria y fusión al pasar las comprobaciones. Los títulos y cuerpos
de PR no incluyen códigos del plan. Las ramas temporales se retiran después de
integrar todo su contenido; `desarrollo` ya no es un paso obligatorio.

La política de protección de `main` y `desarrollo` exige PR y los controles
`compilacion-y-pruebas` y `calidad-codigo`, también para el propietario, y prohíbe
pushes forzados y borrado de ramas. Se permite revisión individual del propietario:
no se exige la aprobación de una segunda persona.

## Límites

No se implementaron PR-008 ni posteriores. La app base no tiene actividad de inicio;
no incluye IA, almacenamiento del negocio, cifrado, Docker ni auto-mejora funcional.
No hay datos reales del negocio ni archivos de modelos incluidos.
