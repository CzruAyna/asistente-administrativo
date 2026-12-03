# Instrucciones para agentes

## Preferencias de trabajo

- Redacta títulos y descripciones de PR en español y centrados en el problema,
  el cambio y su validación. No incluyas códigos del plan con el formato `PR-007`
  ni otros identificadores internos de fases o pasos. Evítalos también en commits nuevos.
- Usa `main` como destino habitual. No exijas una rama por fila del plan ni una
  promoción adicional desde `desarrollo` para cambios compatibles.
- Reutiliza una rama de trabajo adecuada si existe. Si GitHub exige PR, usa solo
  una rama temporal para el cambio, con nombre descriptivo en español.
- Integra en cuanto el cambio autorizado sea compatible, no tenga conflictos ni
  problemas bloqueantes y pasen todos los controles requeridos. No esperes a otro
  hito ni solicites una nueva aprobación rutinaria para fusionar ese trabajo.
- Después de fusionar, elimina la rama temporal si no contiene trabajo pendiente.
  Conserva commits y PR; no borres ramas protegidas ni trabajo sin integrar.
- Mantén las protecciones de `main` y sus comprobaciones de compilación y calidad.

## Guías vigentes

[CONTRIBUIR.md](CONTRIBUIR.md) y estas instrucciones definen el flujo actual.
Sus reglas sustituyen la estrategia antigua de ramas y numeración de PR descrita
como propuesta en `docs/plan.md`. El plan conserva su valor como hoja de ruta técnica;
sus códigos pueden consultarse internamente, pero no se trasladan a títulos ni
cuerpos de PR. Agrupa tareas relacionadas en cambios coherentes sin ampliar el
alcance que autorice el usuario.

Respeta la arquitectura, la privacidad y el idioma del proyecto. Usa datos ficticios
para las comprobaciones y nunca publiques credenciales, bases, modelos o respaldos.
