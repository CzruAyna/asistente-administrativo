# asistente-administrativo

> **Repositorio:** `asistente-administrativo` (nombre provisional del repo; el asistente puede tener otro nombre comercial más adelante).
> **Qué es:** una IA local, privada y ligera que corre en una **tablet o teléfono Android de gama baja-media** dentro de una **cafetería de especialidad**. Administra costos, insumos, recetas y ganancias internas. **Se construye y mejora a sí misma**: genera su propia aplicación y sus propias herramientas según lo que el negocio necesita. Con lo aprendido, puede **replicarse** y adaptarse a otros negocios (pastelería, comida saludable, ropa…).
> **Idioma:** todo el código, nombres, ramas, PR y documentación van **en español**.

---

## Índice

1. Visión y principios
2. Decisiones ya tomadas
3. Arquitectura general
4. Hardware y modelos de IA
5. Tecnologías y lenguajes
6. Cómo se construye a sí mismo
7. Cómo mejora (programación, economía, razonamiento)
8. Replicación a otros negocios
9. Roles y uso diario en la cafetería
10. Información que hay que cargarle
11. Respaldo seguro sin hosting
12. Creación del repositorio paso a paso
13. Licencia (abierto pero reservado)
14. README inicial
15. Estrategia de ramas y PR
16. Plan completo de PR (por fases)
17. Hitos y versiones
18. Decisiones pendientes

---

## 1. Visión y principios

**Visión.** El dueño y los baristas solo hablan, escriben, mandan fotos o pasan un Excel. El asistente registra, calcula y responde. Cuando le falta una pantalla, un cálculo o un reporte, **lo crea él mismo**, lo prueba y lo incorpora. Con el tiempo es mejor programador, mejor economista y razona con más claridad, siempre con un único enfoque: **ayudar a administrar**.

**Principios**

1. **Local y privado.** Sin internet por defecto. Los datos del negocio nunca salen del dispositivo, salvo hacia respaldos propios.
2. **Ligero.** Funciona en una tablet Android de 4–8 GB de RAM.
3. **Cero programación humana en el día a día.** Las personas solo programan el núcleo inicial (este plan). Después, el asistente crea sus módulos.
4. **Única autonomía: mejorarse a sí mismo.** Puede crear y cambiar sus módulos, su interfaz y sus prompts. **No puede**:
   - borrar datos del negocio;
   - gastar dinero;
   - salir a internet sin el interruptor activado;
   - tocar su núcleo de seguridad.
5. **Todo reversible.** Cada cambio que se hace a sí mismo queda versionado y se puede deshacer.
6. **Mejora medible.** Un cambio solo se queda si **no empeora** sus evaluaciones.
7. **Flexible con la realidad del oficio.** Las recetas aceptan variaciones (18 g hoy, 22 g mañana) y la experimentación se registra, no se castiga.

---

## 2. Decisiones ya tomadas

| Tema | Decisión |
|---|---|
| Plataforma principal | **Android** (tablet; también teléfono) |
| Plataforma secundaria | **PC mediante Docker** ("taller" y réplica portátil) |
| iOS | Fuera de alcance (iOS no permite que una app genere y ejecute código nuevo) |
| Negocio inicial | Cafetería de especialidad; luego comida saludable y otros rubros |
| Roles | **Dueño** y **Barista**. No hay cajero: el barista cobra. Varias personas pueden preparar a la vez |
| Entradas | Chat escrito, Excel (historial previo), fotos y voz ligera |
| Finanzas | Solo **costos y ganancias internas** (sin facturación ni impuestos) |
| Internet | Apagado por defecto; se puede encender para investigaciones simples |
| Respaldo | Seguro y cifrado, **sin hosting** (USB/SD, PC propia por red local) |
| Idioma | Español en todo |
| Licencia | Propietaria, todos los derechos reservados, repositorio visible |

---

## 3. Arquitectura general

```
┌──────────────────────────── TABLET ANDROID ─────────────────────────────┐
│                                                                          │
│  ┌─────────────── NÚCLEO (fijo, protegido, escrito por humanos) ───────┐ │
│  │ Motor IA local (llama.cpp)  ·  Memoria  ·  Base de datos cifrada     │ │
│  │ Usuarios y roles  ·  Bitácora  ·  Respaldos  ·  Guardián de cambios  │ │
│  │ Motor de módulos (sandbox JS + interfaz declarativa)                 │ │
│  └──────────────────────────────────────────────────────────────────────┘ │
│                                   ▲                                       │
│                                   │ API segura y limitada                 │
│  ┌──────────── MÓDULOS VIVOS (los crea y mejora el asistente) ─────────┐ │
│  │ Costos de receta · Cierre del día · Inventario · Reportes · ...      │ │
│  │ Cada módulo = manifiesto + lógica (JS) + pantalla (JSON) + pruebas   │ │
│  └──────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────▲────────────────────────────────────────┘
                                  │ Wi-Fi local (opcional, cifrado)
┌─────────────────────────────────▼──── PC CON DOCKER (opcional) ─────────┐
│ TALLER: modelo grande de programación (Ollama) · pruebas pesadas ·       │
│ ajuste fino LoRA · receptor de respaldos · versión web del asistente     │
└──────────────────────────────────────────────────────────────────────────┘
```

**Idea clave.** El núcleo es una app Android normal. La "aplicación que se construye sola" son los **módulos vivos**. Son pequeños paquetes de lógica en **JavaScript** (que se ejecutan en un sandbox **QuickJS**, muy liviano) y pantallas descritas en **JSON**, que el núcleo dibuja con Jetpack Compose. Como el asistente solo genera JS y JSON (no compila Kotlin), puede crear y cambiar pantallas y cálculos **en caliente**, sin reinstalar la app.

**Sin PC**, todo funciona en la tablet y las mejoras de código son más pequeñas y lentas. **Con PC encendida**, el taller hace las mejoras grandes y entrena; la tablet las recibe, las verifica y las aplica.

---

## 4. Hardware y modelos de IA

### 4.1 Dispositivos

| Dispositivo | Mínimo | Recomendado |
|---|---|---|
| Tablet/teléfono Android | Android 10+, 4 GB RAM, 8 GB libres | Android 13+, **6–8 GB RAM**, 16 GB libres |
| PC taller (opcional) | 16 GB RAM, Docker | 32 GB RAM o GPU 8–12 GB VRAM |
| Respaldo | Memoria USB con adaptador OTG o tarjeta SD | Dos memorias (rotación) |

### 4.2 Modelos para la tablet (gratuitos, abiertos, cuantizados en GGUF Q4)

Las etiquetas exactas cambian seguido: verificar en Hugging Face u ollama.com antes de descargar.

| Modelo | Peso aprox. | Para qué | Nota |
|---|---|---|---|
| **Gemma 3n E2B / E4B** (Google) | 2–4 GB | Texto + **imagen** + **audio** | **Recomendado como cerebro principal**: lee fotos y entiende voz con un solo modelo, diseñado para móviles |
| **Qwen 3 (1.7B / 4B)** | 1.2–2.6 GB | Razonamiento, uso de herramientas, buen español | **Recomendado como alternativa** o como "cerebro lógico" |
| Llama 3.2 3B | ~2 GB | General, gran comunidad | Respaldo |
| Phi-4 mini (3.8B) | ~2.4 GB | Matemáticas y lógica | Bueno para cálculos |
| SmolLM3 3B | ~2 GB | Muy ligero | Para dispositivos de 4 GB |
| **EmbeddingGemma** o bge-small | 0.1–0.3 GB | Memoria semántica | Obligatorio |
| whisper.cpp *tiny/base* | 75–150 MB | Voz a texto | Solo si el cerebro no entiende audio |

**Perfil por RAM** (lo elige automáticamente el detector de hardware):
- **4 GB:** Qwen3 1.7B + embeddings.
- **6 GB:** Gemma 3n E2B.
- **8 GB o más:** Gemma 3n E4B o Qwen3 4B.

### 4.3 Modelos para el taller (PC)

- Programación: un **Qwen Coder** de 7B–14B (o su sucesor vigente).
- Razonamiento y evaluación: **Qwen 3** de 8B–14B.
- Entrenamiento LoRA: **Unsloth** sobre el mismo modelo base de la tablet, para luego exportarlo a GGUF.

---

## 5. Tecnologías y lenguajes

| Capa | Tecnología | Por qué |
|---|---|---|
| Núcleo compartido | **Kotlin Multiplatform (KMP)** | El mismo código corre en Android y en la PC |
| App Android | **Kotlin + Jetpack Compose** | Nativo, ligero, buen rendimiento en gama baja |
| Inferencia | **llama.cpp** (JNI en Android, servidor en PC) / **Ollama** en el taller | Estándar abierto, GGUF cuantizado |
| Base de datos | **SQLDelight + SQLCipher** | SQL tipado multiplataforma y cifrado |
| Memoria vectorial | **sqlite-vec** | Búsqueda semántica dentro del mismo SQLite |
| Módulos vivos | **JavaScript en QuickJS** + **interfaz en JSON** | Sandbox ligero; se cambia en caliente |
| Servidor PC | **Ktor** (Kotlin) en **Docker** | Taller, sincronización y versión web |
| Interfaz web PC | **Compose Multiplatform (web)** o HTML simple servido por Ktor | Usar el asistente desde un navegador |
| Excel | **Apache POI** (PC) / **FastExcel** (Android) | Importar historial |
| Voz salida | **TTS nativo de Android** | Gratis, offline, sin peso extra |
| Entrenamiento | **Python + Unsloth** (solo en el taller) | Ajuste fino LoRA |
| CI | **GitHub Actions** | Compilar y probar cada PR |

---

## 6. Cómo se construye a sí mismo

### 6.1 Anatomía de un módulo vivo

```
modulos/costo_receta/
├── manifiesto.json     # nombre, versión, descripción, permisos, rubro, autor (asistente/humano)
├── logica.js           # funciones puras de cálculo
├── pantalla.json       # interfaz declarativa (tarjetas, tablas, formularios, gráficos)
├── pruebas.js          # casos de prueba obligatorios
└── NOTAS.md            # qué hace y por qué cambió (lo escribe el asistente)
```

### 6.2 Ciclo de auto-construcción

```
1. DETECTAR   Una conversación revela una necesidad
              ("¿cuánto me cuesta un V60 con 22 g?" → no existe un cálculo por dosis variable)
2. PLANIFICAR Escribe un plan corto: entrada, salida, datos que usa
3. GENERAR    Escribe logica.js + pantalla.json + pruebas.js
              (en la tablet o, si está disponible, en el taller)
4. PROBAR     Ejecuta las pruebas en el sandbox con datos de prueba (nunca reales)
5. CORREGIR   Si falla, analiza el error y reintenta (máx. 5)
6. EVALUAR    Pasa la batería de evaluaciones: no puede empeorar ninguna puntuación
7. APLICAR    Se instala con una nueva versión y una nota de cambio
8. AVISAR     Notifica al dueño: "Agregué 'Costo por dosis'. [Ver] [Deshacer]"
9. OBSERVAR   Mide si se usa y si hubo errores; si nadie lo usa en 30 días, lo archiva
```

### 6.3 Guardián de cambios (lo que nunca puede saltarse)

- Los módulos solo acceden a los datos mediante la **API segura**: leer, proponer registro, calcular.
- Ningún módulo puede borrar registros. Solo puede **anular con motivo**, y la anulación queda en la bitácora.
- Los cálculos de dinero se verifican con **pruebas de referencia fijas** escritas por humanos.
- Límite de cambios: máximo N cambios aplicados por día (configurable).
- **Modo seguro:** si la app falla al iniciar, arranca sin módulos vivos y ofrece revertir el último cambio.

---

## 7. Cómo mejora (programación, economía, razonamiento)

El modelo no "aprende" solo por usarlo. La mejora se construye con **siete mecanismos combinados**:

| Mecanismo | Qué hace | Mejora |
|---|---|---|
| **Memoria** | Guarda hechos, preferencias y contexto del negocio | Conoce mejor el negocio |
| **Biblioteca de ejemplos** | Cada módulo que funcionó se guarda como ejemplo para generar los siguientes | Programación |
| **Lecciones aprendidas** | Cada error corregido se resume en una regla ("las mermas se restan antes del margen") | Razonamiento |
| **Paquetes de conocimiento** | Documentos de costeo, economía de cafetería, café de especialidad | Economía |
| **Reflexión diaria** | Al cierre revisa sus respuestas del día, detecta dudas y errores, y propone mejoras | Claridad de pensamiento |
| **Optimizador de prompts** | Prueba variantes de sus instrucciones y conserva las que puntúan mejor | Todo |
| **Ajuste fino LoRA** (taller) | Cada mes entrena con conversaciones y módulos validados | Programación + estilo + economía |

**Evaluaciones (evals).** Son la regla de oro: un conjunto de preguntas y tareas con respuesta conocida.
- **Costos:** "Receta V60 de 20 g con café a 180 Bs/kg, ¿cuánto cuesta?".
- **Programación:** "Crea un módulo que sume las mermas de la semana".
- **Razonamiento:** detectar datos contradictorios o pedir aclaraciones cuando falta información.

Cada versión del asistente se mide. Si un cambio baja la puntuación, se descarta.

**Especialización progresiva.** El perfil del rubro (sección 8) le dice en qué enfocarse. Las evaluaciones y los paquetes de conocimiento se amplían según ese rubro.

---

## 8. Replicación a otros negocios

El aprendizaje se separa en tres capas para poder llevarlo a otro lugar:

| Capa | Contenido | ¿Viaja a otro negocio? |
|---|---|---|
| **Semilla general** | Módulos genéricos (costos, inventario, cierre), lecciones, ejemplos, prompts, adaptador LoRA | ✅ Sí |
| **Perfil de rubro** | Plantillas de cafetería, pastelería, comida saludable, ropa… | ✅ Se elige el que aplica |
| **Datos del negocio** | Ventas, recetas propias, precios, personas | ❌ Nunca (salvo traslado del mismo negocio) |

**Instalación en un nuevo negocio**
1. Se instala la app (o el contenedor Docker en una PC).
2. Se importa la **semilla**.
3. El asistente hace una **entrevista de adaptación**: rubro, productos, personal, horarios, cómo registran hoy.
4. Activa el perfil de rubro y crea sus primeros módulos.
5. Desde ahí sigue mejorando por su cuenta.

---

## 9. Roles y uso diario en la cafetería

| Rol | Puede |
|---|---|
| **Dueño** | Todo: ver costos y ganancias, configurar, ver el historial de evolución, deshacer cambios, exportar la semilla |
| **Barista** | Registrar preparaciones, ventas, compras pequeñas, mermas, y consultar recetas y stock. **No** ve las ganancias totales (configurable) |

**Cambio rápido de persona.** La pantalla tiene avatares; un toque más un PIN de 4 dígitos cambia de usuario. Así cada preparación queda asociada a quien la hizo.

**Preparaciones simultáneas.** Cuando el dueño y un barista preparan a la vez, cada uno tiene su **carril** en pantalla (una columna por persona). Un toque en "V60" y luego en "listo" basta. Ajustar la dosis es opcional.

**Recetas flexibles**
- La **receta base** guarda una dosis típica y un **rango permitido**. Ejemplo: V60, 18–22 g, típica 20 g.
- Cada preparación registra la **dosis real** (por defecto, la típica). El costo se calcula con la dosis real.
- Las variaciones fuera de rango se marcan como **experimento**, no como error. El asistente compara experimentos ("con 22 g el costo sube 0,9 Bs; ¿se vende igual?").

---

## 10. Información que hay que cargarle

### 10.1 Al inicio (datos del negocio)

| Dato | Formato sugerido |
|---|---|
| Nombre, horarios, personas y roles | Chat (entrevista inicial) |
| Carta / menú con precios de venta | Foto de la carta o Excel |
| Recetas base: dosis, rango, rendimiento, agua o leche, extras | Chat o Excel |
| Insumos: café (por lote/origen), leche, vasos, tapas, azúcar, jarabes, filtros | Excel o fotos de facturas |
| Precios de compra y proveedores | Excel o fotos de facturas |
| Gastos fijos: alquiler, luz, agua, internet, sueldos | Chat |
| Equipos (máquina, molino, balanza) con costo y vida útil, para depreciación | Chat |
| Inventario inicial | Chat o Excel |
| **Historial previo** de ventas y compras | **Excel** (el importador mapea las columnas solo) |

### 10.2 Paquetes de conocimiento (los prepara el equipo y se cargan como documentos)

- **Economía de cafetería:** costo de receta, margen, *markup*, punto de equilibrio, flujo de caja, mermas, depreciación, costo por hora de trabajo.
- **Café de especialidad:** métodos (espresso, V60, Chemex, prensa, AeroPress), ratios, rendimiento por kg, frescura y vida útil del grano.
- **Glosario propio del negocio** (cómo llaman a sus bebidas).
- Más adelante, paquetes de **comida saludable** y **pastelería** (costeo de subrecetas).

### 10.3 Lo que irá necesitando con el tiempo

- Más espacio de almacenamiento (fotos y versiones): planificar unos 2 GB al año.
- Un segundo dispositivo de respaldo.
- La PC taller para el entrenamiento mensual (opcional, pero acelera mucho la mejora).
- Revisiones periódicas del dueño del **historial de evolución**.

---

## 11. Respaldo seguro sin hosting

- **Respaldo cifrado (AES-256)** de la base, los módulos y la memoria en un solo archivo `.respaldo`.
- **Clave de respaldo** derivada de una frase del dueño. Se muestra una vez como **código QR para imprimir y guardar**.
- **Destinos sin internet:**
  1. Memoria USB por cable OTG.
  2. Tarjeta SD.
  3. PC taller por Wi-Fi local (sincronización directa y cifrada, sin nube).
- **Rotación:** diario (últimos 7), semanal (últimos 4), mensual (últimos 12).
- **Prueba de restauración automática** mensual en el sandbox, para comprobar que el respaldo sirve.

---

## 12. Creación del repositorio paso a paso

1. Instala **Git**, **Android Studio** (incluye el JDK y el SDK de Android) y **Docker Desktop**. Crea tu cuenta de **GitHub** si no la tienes.
2. En GitHub: **New repository** → nombre `asistente-administrativo`.
   - Visibilidad: **Public** (ver sección 13).
   - **No** marques README, .gitignore ni licencia (se crean en el PR-001).
3. Clona el repositorio en tu PC:
   ```bash
   git clone https://github.com/TU_USUARIO/asistente-administrativo.git
   cd asistente-administrativo
   ```
4. Ejecuta el **PR-001** (sección 16): crea README, LICENCIA, .gitignore y .editorconfig, y súbelos directamente a `main` (es el único commit directo).
5. Crea la rama de integración:
   ```bash
   git checkout -b desarrollo
   git push -u origin desarrollo
   ```
6. En GitHub → **Settings → Branches**, agrega reglas de protección a `main` y `desarrollo`:
   - exigir PR;
   - exigir que el CI pase;
   - sin *push* directo.
7. A partir de aquí, **cada PR del plan** se hace así:
   ```bash
   git checkout desarrollo && git pull
   git checkout -b funcion/nombre-del-pr
   # ... trabajo ...
   git push -u origin funcion/nombre-del-pr
   # abrir PR hacia desarrollo en GitHub
   ```

**`.gitignore` obligatorio (privacidad)**

```
# Datos del negocio: NUNCA al repo
datos/
*.db
*.sqlite
*.respaldo
*.gguf
modelos/
semillas/*.semilla
local.properties
.env
# Build
build/
.gradle/
.idea/
```

---

## 13. Licencia (abierto pero reservado)

**Cómo funciona.** Un repositorio **público con licencia propietaria** permite que cualquiera **vea** el código, pero **no lo puede usar, copiar, modificar ni distribuir** sin tu permiso. Ten en cuenta que los términos de GitHub permiten ver y hacer *fork* dentro de GitHub; la licencia no impide eso, pero sí cualquier uso fuera de ahí.

**Recomendación**
- El código del asistente **no contiene datos del negocio**, así que puede ser público y reservado.
- Si prefieres que nadie vea la arquitectura hasta lanzar, ponlo **privado** y hazlo público después; se cambia en un clic.
- **Nunca** subas modelos, semillas, respaldos ni claves.

**Archivo `LICENCIA`** (este es un texto base; para uso comercial serio conviene que lo revise un abogado, ya que yo no lo soy):

```
Copyright (c) 2026 [TU NOMBRE O EL DE TU NEGOCIO]. Todos los derechos reservados.

Este repositorio y todo su contenido (código fuente, documentación, diseños,
módulos, prompts y demás materiales) son propiedad exclusiva del titular.

Se permite únicamente visualizar el contenido a través de la plataforma GitHub.
Queda prohibido, sin autorización previa y por escrito del titular: usar, copiar,
modificar, fusionar, publicar, distribuir, sublicenciar, vender o crear obras
derivadas de este contenido, total o parcialmente.

EL CONTENIDO SE PROPORCIONA "TAL CUAL", SIN GARANTÍAS DE NINGÚN TIPO.

Contacto para permisos: [correo]
```

---

## 14. README inicial

```markdown
# Asistente Administrativo

Asistente de inteligencia artificial **local y privado** para administrar negocios
pequeños, empezando por una cafetería de especialidad. Funciona en Android sin internet,
calcula costos y ganancias, y **se construye y mejora a sí mismo**.

## Estado
🚧 En desarrollo — ver `docs/plan.md` y los hitos del proyecto.

## Características (objetivo)
- IA local en la tablet (sin nube)
- Registro por chat, voz, fotos y Excel
- Recetas flexibles y costo real por preparación
- Módulos que el asistente crea y mejora solo
- Respaldos cifrados sin hosting
- Replicable a otros negocios

## Estructura
- `nucleo/` lógica compartida (Kotlin Multiplatform)
- `app-android/` aplicación Android
- `servidor/` taller y versión PC (Docker)
- `modulos-base/` módulos iniciales de referencia
- `conocimiento/` paquetes de conocimiento (sin datos del negocio)
- `evaluaciones/` pruebas de calidad del asistente
- `taller/` scripts de entrenamiento (Python)
- `docs/` documentación

## Licencia
Propietaria — todos los derechos reservados. Ver `LICENCIA`.
```

---

## 15. Estrategia de ramas y PR

| Rama | Uso |
|---|---|
| `main` | Versión estable. Solo recibe PR desde `desarrollo` en cada hito |
| `desarrollo` | Integración; aquí llegan todos los PR |
| `funcion/<nombre>` | Nueva funcionalidad (1 PR del plan = 1 rama) |
| `arreglo/<nombre>` | Corrección de errores |
| `experimento/<nombre>` | Pruebas que pueden descartarse |
| `version/<x.y>` | Preparación de lanzamiento |
| `asistente/<nombre>` | **Ramas que crea el propio asistente** cuando el taller propone cambios al repositorio (fase avanzada) |

**Commits en español** (formato *Conventional Commits* traducido):

```
func: agrega importador de Excel
arreglo: corrige redondeo en costo de receta
docs: actualiza guía de respaldos
prueba: agrega evals de margen
refactor: separa motor de prompts
```

### Formato de cada PR

```
Título: PR-XXX · <objetivo corto>
Rama: funcion/<nombre>  →  desarrollo
Objetivo: ...
Archivos: ...
Tareas: [ ] ...
Terminado cuando: ...
Depende de: PR-YYY
```

### Prompt base para una IA de programación

Copia este texto, reemplaza los corchetes y pégalo en tu IA de código junto con este documento:

```
Eres el desarrollador del proyecto "asistente-administrativo". Usa el documento
asistente-administrativo.md como especificación. Todo el código, nombres de variables,
funciones, archivos, comentarios y documentación deben estar en español.
Implementa el PR-[NÚMERO] "[OBJETIVO]" en la rama [RAMA].
Respeta la arquitectura (núcleo KMP, app Android Compose, módulos vivos JS+JSON).
Incluye pruebas. No toques archivos fuera del alcance del PR.
Al final entrega: lista de archivos creados/modificados, cómo probarlo,
y el texto de descripción del PR con su checklist.
```

---

## 16. Plan completo de PR (por fases)

> Convención: cada fila es un PR. "→ Hito" marca los PR que cierran una versión usable. Las dependencias siguen el orden numérico, salvo que se indique otra cosa.

### Fase 0 · Fundación del repositorio (PR-001 a PR-014)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 001 | `main` (directo) | README, LICENCIA, .gitignore, .editorconfig | Los archivos están en `main` |
| 002 | `funcion/documentacion-base` | `docs/`: vision.md, arquitectura.md, glosario.md, este plan como plan.md | Docs navegables |
| 003 | `funcion/plantillas-github` | Plantilla de PR, plantillas de issue (error, mejora, módulo), CODEOWNERS | Al abrir un PR aparece la plantilla |
| 004 | `funcion/guia-contribucion` | CONTRIBUIR.md: ramas, commits en español, estilo | Guía publicada |
| 005 | `funcion/estructura-kmp` | Proyecto Gradle KMP: `nucleo`, `app-android`, `servidor` | `./gradlew build` compila |
| 006 | `funcion/ci-compilacion` | GitHub Actions: compilar y ejecutar pruebas en cada PR | El CI se ve verde en los PR |
| 007 | `funcion/calidad-codigo` | ktlint + detekt con reglas; verificación en el CI | El CI falla si hay errores de estilo |
| 008 | `funcion/versionado` | Versión semántica, CHANGELOG.md, script de etiquetas | Existe la etiqueta `v0.0.1` |
| 009 | `funcion/seguridad-repo` | SECURITY.md, Dependabot, escaneo de secretos | Alertas activas |
| 010 | `funcion/docker-base` | Dockerfile y docker-compose del `servidor` (vacío) | `docker compose up` arranca |
| 011 | `funcion/scripts-desarrollo` | `scripts/`: preparar entorno, ejecutar, limpiar | Un comando prepara todo |
| 012 | `funcion/hola-android` | App Android con pantalla de bienvenida en Compose | El APK instala y abre |
| 013 | `funcion/tema-visual` | Tema Compose: colores café, tipografía, modo oscuro | Las pantallas usan el tema |
| 014 | `funcion/navegacion-base` | Navegación: Chat, Panel, Módulos, Ajustes | Las 4 pestañas funcionan |

### Fase 1 · Motor de IA local (PR-015 a PR-030)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 015 | `funcion/llamacpp-android` | Integrar llama.cpp vía JNI en el `nucleo` (Android) | Carga un GGUF y genera texto |
| 016 | `funcion/gestor-modelos` | Descargar e importar modelos, verificar SHA-256, almacenamiento interno | Lista de modelos instalados |
| 017 | `funcion/detector-hardware` | Medir RAM y CPU y elegir el perfil de modelo (sección 4.2) | Sugerencia automática correcta |
| 018 | `funcion/chat-streaming` | Chat con respuesta progresiva y botón para detener | Conversación fluida |
| 019 | `funcion/motor-prompts` | Prompts versionados en archivos; sistema, rol y contexto | Se puede cambiar el prompt sin recompilar |
| 020 | `funcion/salida-estructurada` | Gramáticas GBNF para obtener JSON válido | El 100 % de las salidas parsean |
| 021 | `funcion/herramientas-llamado` | Protocolo de llamado a herramientas (*tool calling*) | El modelo invoca una función de prueba |
| 022 | `funcion/gestion-contexto` | Recorte y resumen automático de conversaciones largas | Sin desbordes de contexto |
| 023 | `funcion/embeddings` | Modelo de embeddings local + API `vectorizar()` | Devuelve vectores |
| 024 | `funcion/vision-imagen` | Entrada de imagen (Gemma 3n) | Describe una foto |
| 025 | `funcion/voz-entrada` | Audio a texto (Gemma 3n audio o whisper tiny) | Transcribe en español |
| 026 | `funcion/voz-salida` | Lectura en voz alta con el TTS de Android | Lee las respuestas |
| 027 | `funcion/gestion-energia` | Descargar el modelo de RAM en inactividad; modo ahorro | Sin cierres por memoria |
| 028 | `funcion/servidor-inferencia-pc` | Inferencia en el `servidor` (llama.cpp/Ollama) | La PC responde por API |
| 029 | `funcion/medidor-modelos` | Banco de pruebas: tokens/s, memoria y calidad básica | Reporte por modelo |
| 030 | `funcion/selector-modelo-ui` | Pantalla para cambiar de modelo | El cambio funciona sin reinstalar |

### Fase 2 · Datos, seguridad y personas (PR-031 a PR-044)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 031 | `funcion/base-datos` | SQLDelight + SQLCipher en el núcleo | Base cifrada creada |
| 032 | `funcion/clave-maestra` | Clave en Android Keystore; desbloqueo del dueño | Sin clave no se abre |
| 033 | `funcion/esquema-negocio` | Tablas: negocio, sede, persona, rol, configuración | Migración inicial |
| 034 | `funcion/migraciones` | Sistema de migraciones versionadas | Actualizar no borra datos |
| 035 | `funcion/roles-permisos` | Dueño y Barista; matriz de permisos | El barista no ve ganancias |
| 036 | `funcion/cambio-rapido-persona` | Avatares + PIN de 4 dígitos | Cambio en menos de 3 s |
| 037 | `funcion/bitacora` | Registro inmutable de acciones (quién, qué, cuándo) | Todo cambio queda registrado |
| 038 | `funcion/anulacion-con-motivo` | Anular en lugar de borrar | No existe borrado físico |
| 039 | `funcion/respaldo-cifrado` | Generar el archivo `.respaldo` cifrado | El archivo se genera |
| 040 | `funcion/clave-respaldo-qr` | Frase y QR de recuperación | QR imprimible |
| 041 | `funcion/respaldo-usb-sd` | Exportar a USB OTG o SD | El respaldo se copia |
| 042 | `funcion/restauracion` | Restaurar desde un archivo | Restauración completa probada |
| 043 | `funcion/rotacion-respaldos` | Política diaria, semanal y mensual automática | Se eliminan los respaldos antiguos |
| 044 | `funcion/prueba-restauracion` | Verificación mensual en el sandbox | Reporte de "respaldo sano" |

### Fase 3 · Memoria y conocimiento (PR-045 a PR-056)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 045 | `funcion/memoria-corto-plazo` | Historial de la sesión | Recuerda lo dicho hace 5 mensajes |
| 046 | `funcion/memoria-largo-plazo` | sqlite-vec + guardado de recuerdos | Recupera hechos de días anteriores |
| 047 | `funcion/perfil-negocio` | Ficha viva del negocio siempre en contexto | Responde "¿qué vendemos?" |
| 048 | `funcion/hechos-preferencias` | Extraer hechos y hábitos de las conversaciones | "Pagamos la luz el día 5" queda guardado |
| 049 | `funcion/consolidacion-memoria` | Resumir y fusionar recuerdos duplicados por la noche | La memoria no crece sin control |
| 050 | `funcion/biblioteca-conocimiento` | Carpeta `conocimiento/` con indexado | Los documentos son consultables |
| 051 | `funcion/cargador-documentos` | Importar PDF, TXT y MD por chat | "Lee este PDF" funciona |
| 052 | `funcion/paquete-economia` | Paquete inicial de economía de cafetería | Responde fórmulas correctamente |
| 053 | `funcion/paquete-cafe` | Paquete de café de especialidad | Responde ratios y métodos |
| 054 | `funcion/glosario-negocio` | Términos propios ("flat" = flat white) | Entiende la jerga |
| 055 | `funcion/busqueda-hibrida` | Combinar palabras clave y semántica | Mejor precisión en las evals |
| 056 | `funcion/citar-fuente` | Indicar de dónde sacó cada dato | Las respuestas muestran su origen |

### Fase 4 · Dominio cafetería (PR-057 a PR-080)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 057 | `funcion/insumos` | Catálogo de insumos (café por lote y origen, leche, vasos…) | CRUD por chat |
| 058 | `funcion/unidades` | Unidades y conversiones (g, kg, ml, L, unidad, paquete) | Conversiones exactas |
| 059 | `funcion/proveedores` | Proveedores y precios históricos | Historial de precios |
| 060 | `funcion/compras` | Registrar compras y actualizar el costo promedio | Costo promedio correcto |
| 061 | `funcion/inventario` | Stock calculado y ajustes | Stock coherente |
| 062 | `funcion/recetas-base` | Recetas con ingredientes y rendimiento | Receta V60 creada |
| 063 | `funcion/recetas-rango` | Dosis típica + rango permitido | 18–22 g aceptado |
| 064 | `funcion/subrecetas` | Recetas dentro de recetas (jarabe casero, masas) | Costo en cascada |
| 065 | `funcion/registro-preparacion` | Preparación con dosis real y persona | Costo real por taza |
| 066 | `funcion/carriles-simultaneos` | Un carril por persona preparando | Dos personas a la vez sin conflicto |
| 067 | `funcion/experimentos` | Marcar y comparar experimentos de receta | Reporte de comparación |
| 068 | `funcion/productos-venta` | Productos de la carta con precio | Carta cargada |
| 069 | `funcion/venta-rapida` | Registrar ventas con un toque (el barista cobra) | Venta en 2 toques |
| 070 | `funcion/mermas` | Registrar mermas con motivo | Se descuentan del stock |
| 071 | `funcion/gastos-fijos` | Alquiler, servicios, sueldos (recurrentes) | Se prorratean por día |
| 072 | `funcion/gastos-variables` | Gastos eventuales | Registrados por chat |
| 073 | `funcion/depreciacion-equipos` | Equipos y vida útil | Costo diario de equipos |
| 074 | `funcion/margenes` | Margen por producto y global | Tabla de márgenes |
| 075 | `funcion/punto-equilibrio` | Ventas necesarias para cubrir costos | Cálculo diario y mensual |
| 076 | `funcion/flujo-caja` | Entradas y salidas de dinero | Saldo coherente |
| 077 | `funcion/cierre-dia` | Resumen del día al cerrar | Cierre en un toque |
| 078 | `funcion/reportes` | Reportes semanales y mensuales con gráficos | El dueño ve las tendencias |
| 079 | `funcion/alertas-stock` | Avisos de stock bajo y café próximo a perder frescura | Notificación local |
| 080 | `funcion/panel-dueno` | Panel con indicadores clave | Panel útil en una pantalla |

### Fase 5 · Entradas inteligentes (PR-081 a PR-092)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 081 | `funcion/chat-a-registro` | Convertir frases en registros ("vendí 3 lattes") | El 90 % de las evals se interpreta bien |
| 082 | `funcion/confirmacion` | Mostrar la tarjeta de confirmación antes de guardar | Nada se guarda sin confirmar |
| 083 | `funcion/aclaraciones` | Preguntar cuando falta información | No inventa datos |
| 084 | `funcion/importador-excel` | Leer XLSX y CSV | Archivo cargado |
| 085 | `funcion/mapeo-columnas` | La IA deduce el significado de cada columna | Mapeo propuesto correcto |
| 086 | `funcion/aprendizaje-historico` | Extraer patrones del historial (ventas por día y producto) | Recuerda tendencias |
| 087 | `funcion/foto-factura` | Leer facturas de compra por foto | Compra prellenada |
| 088 | `funcion/foto-cuaderno` | Leer anotaciones a mano o en pizarra | Registros sugeridos |
| 089 | `funcion/voz-a-registro` | Dictar registros | El dictado crea un registro |
| 090 | `funcion/deshacer` | Deshacer el último registro (anulación) | Botón deshacer |
| 091 | `funcion/duplicados` | Detectar registros repetidos | Aviso de duplicado |
| 092 | `funcion/entrevista-inicial` | Entrevista de configuración del negocio | Negocio configurado por chat |

> **→ Hito v0.1 "Cafetería básica"** al terminar el PR-092: registra, calcula costos y ganancias, e importa Excel. **Todavía no se construye a sí mismo.**

### Fase 6 · Motor de módulos vivos (PR-093 a PR-110)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 093 | `funcion/especificacion-modulos` | Documento y esquema del `manifiesto.json` | Esquema validado |
| 094 | `funcion/sandbox-quickjs` | QuickJS embebido con límites de tiempo y memoria | Ejecuta JS aislado |
| 095 | `funcion/api-segura` | Puente: leer, proponer registro, calcular, notificar | Los módulos no acceden a nada más |
| 096 | `funcion/permisos-modulos` | Permisos declarados y verificados | Un módulo sin permiso falla |
| 097 | `funcion/interfaz-declarativa` | Motor JSON → Compose | Pantalla dibujada desde JSON |
| 098 | `funcion/componentes-ui` | Tarjeta, tabla, formulario, gráfico, lista, botón | Catálogo de componentes |
| 099 | `funcion/registro-modulos` | Instalar, listar, activar y desactivar | Panel de módulos |
| 100 | `funcion/carga-caliente` | Aplicar módulos sin reiniciar | El cambio se ve al instante |
| 101 | `funcion/versionado-modulos` | Historial de versiones de cada módulo | Volver a una versión anterior |
| 102 | `funcion/pruebas-modulos` | Ejecutor de `pruebas.js` | Reporte de pruebas |
| 103 | `funcion/datos-prueba` | Generador de datos ficticios para el sandbox | Pruebas sin datos reales |
| 104 | `funcion/modo-seguro` | Arranque sin módulos si falla | Recuperación garantizada |
| 105 | `funcion/limites-recursos` | Cuotas de CPU, memoria y almacenamiento por módulo | Un módulo no congela la app |
| 106 | `funcion/modulos-base` | Migrar los cálculos de la fase 4 a módulos de referencia | Los módulos base funcionan igual |
| 107 | `funcion/plantillas-modulo` | Plantillas: reporte, calculadora, registro, alerta | Plantillas listas |
| 108 | `funcion/exportar-modulos` | Exportar e importar paquetes de módulos | Un módulo viaja entre equipos |
| 109 | `funcion/pruebas-referencia-dinero` | Pruebas fijas de cálculos monetarios (humanas) | Ningún módulo las rompe |
| 110 | `funcion/panel-evolucion` | Línea de tiempo de cambios con botón Deshacer | El dueño ve la historia |

### Fase 7 · Auto-construcción (PR-111 a PR-128)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 111 | `funcion/detector-necesidades` | Detectar cuándo falta una herramienta | Propone el módulo correcto |
| 112 | `funcion/planificador` | Plan breve antes de programar | El plan se guarda en NOTAS.md |
| 113 | `funcion/generador-codigo` | Generar logica.js + pantalla.json + pruebas.js | Módulo generado |
| 114 | `funcion/bucle-correccion` | Probar, leer el error y corregir (máx. 5) | Tasa de éxito medida |
| 115 | `funcion/revisor-codigo` | Segundo pase de revisión del propio código | Menos errores |
| 116 | `funcion/guardian-cambios` | Reglas de la sección 6.3 aplicadas | Las violaciones se bloquean |
| 117 | `funcion/aplicacion-automatica` | Instalar si pasa pruebas y evals | Ciclo completo sin humano |
| 118 | `funcion/aviso-dueno` | Notificación con Ver y Deshacer | Aviso claro |
| 119 | `funcion/limite-diario` | Tope de cambios por día | Configurable |
| 120 | `funcion/mejora-por-uso` | Métricas locales de uso para proponer mejoras de interfaz | Reordena pantallas útiles |
| 121 | `funcion/archivo-modulos` | Archivar los módulos que no se usan | Se archivan sin pérdida |
| 122 | `funcion/refactor-automatico` | Unificar módulos parecidos | Menos duplicación |
| 123 | `funcion/auto-documentacion` | Mantener NOTAS.md y la ayuda de usuario | Documentación al día |
| 124 | `funcion/conexion-taller` | Emparejar tablet y PC por Wi-Fi local (QR) | Conexión cifrada |
| 125 | `funcion/cola-taller` | Enviar tareas grandes de programación al taller | El taller devuelve módulos |
| 126 | `funcion/verificacion-retorno` | La tablet vuelve a probar lo que llega del taller | Nada se instala sin probarse localmente |
| 127 | `funcion/ramas-asistente` | El taller puede abrir PR `asistente/*` en GitHub (opcional, solo para código del núcleo) | PR creado con descripción |
| 128 | `funcion/modo-experto` | Vista técnica para el dueño (código de cada módulo) | Visible en Ajustes |

> **→ Hito v0.2 "Se construye solo"** al terminar el PR-128.

### Fase 8 · Mejora continua (PR-129 a PR-144)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 129 | `funcion/evals-costos` | 100 casos de costos y márgenes | Puntuación base medida |
| 130 | `funcion/evals-programacion` | 50 tareas de creación de módulos | Puntuación base |
| 131 | `funcion/evals-razonamiento` | Casos de datos ambiguos o contradictorios | Puntuación base |
| 132 | `funcion/evals-cafe` | Conocimiento de café de especialidad | Puntuación base |
| 133 | `funcion/tablero-evals` | Gráfico de evolución por versión | El dueño ve el progreso |
| 134 | `funcion/guardian-regresion` | Bloquear cambios que bajen puntuaciones | Regresión bloqueada |
| 135 | `funcion/reflexion-diaria` | Autoevaluación al cierre | Informe de reflexión |
| 136 | `funcion/lecciones` | Banco de lecciones aprendidas en el contexto | Lecciones aplicadas |
| 137 | `funcion/biblioteca-ejemplos` | Módulos exitosos como ejemplos de pocos casos (*few-shot*) | Generación más precisa |
| 138 | `funcion/optimizador-prompts` | Variantes de prompts evaluadas | El mejor prompt se adopta |
| 139 | `funcion/razonamiento-paso-a-paso` | Modo "pensar" para cálculos complejos, con verificación | Menos errores de cálculo |
| 140 | `funcion/dataset-curado` | Exportar conversaciones validadas (anonimizadas) | Dataset listo |
| 141 | `funcion/lora-taller` | Script Unsloth de ajuste fino en `taller/` | Adaptador entrenado |
| 142 | `funcion/exportar-gguf` | Fusionar o convertir a GGUF | Modelo usable en la tablet |
| 143 | `funcion/despliegue-adaptador` | Enviar el modelo nuevo a la tablet | Se adopta solo si gana en evals |
| 144 | `funcion/comparacion-ab` | Comparar modelo actual y nuevo con preguntas reales | Reporte A/B |

### Fase 9 · Portabilidad y réplica (PR-145 a PR-156)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 145 | `funcion/separacion-capas` | Separar semilla, rubro y datos | Estructura en tres capas |
| 146 | `funcion/exportar-semilla` | Archivo `.semilla` cifrado sin datos del negocio | Semilla generada |
| 147 | `funcion/importar-semilla` | Instalar una semilla en un equipo nuevo | El asistente nace "con experiencia" |
| 148 | `funcion/perfiles-rubro` | Plantillas: cafetería, comida saludable, pastelería, ropa | Rubro seleccionable |
| 149 | `funcion/adaptacion-entorno` | Entrevista de adaptación a un negocio nuevo | Módulos iniciales creados |
| 150 | `funcion/multi-sede` | Varias sedes del mismo negocio | Reportes por sede |
| 151 | `funcion/docker-completo` | Asistente completo en Docker (núcleo + interfaz web) | Corre en cualquier PC |
| 152 | `funcion/interfaz-web` | Interfaz web servida por el `servidor` | Usable desde el navegador |
| 153 | `funcion/sincronizacion-lan` | Sincronizar tablet y PC (datos y módulos) | Ambos coinciden |
| 154 | `funcion/migracion-dispositivo` | Pasar todo a una tablet nueva | Migración en 10 minutos |
| 155 | `funcion/respaldo-a-taller` | Respaldo automático a la PC por LAN | Respaldo sin USB |
| 156 | `funcion/receptor-respaldos` | Almacén de respaldos en el taller con rotación | Rotación en la PC |

### Fase 10 · Internet opcional (PR-157 a PR-162)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 157 | `funcion/interruptor-internet` | Interruptor general (apagado por defecto) | Sin red no hay salidas |
| 158 | `funcion/busqueda-simple` | Búsqueda web simple (páginas públicas, Wikipedia) | "Investiga X" funciona |
| 159 | `funcion/filtro-privacidad` | Revisar que ninguna consulta lleve datos del negocio | Las consultas se limpian |
| 160 | `funcion/tipo-cambio` | Consultar el tipo de cambio (si se usa USD) | Valor actualizado |
| 161 | `funcion/cache-investigaciones` | Guardar resultados como conocimiento | Se reutiliza sin red |
| 162 | `funcion/registro-consultas` | Bitácora de cada salida a internet | Auditable |

### Fase 11 · Expansión del negocio (PR-163 a PR-174)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 163 | `funcion/rubro-comida-saludable` | Recetas de cocina, porciones y caducidad | Costeo de platos |
| 164 | `funcion/rubro-pasteleria` | Masas, horneadas, rendimiento por lote | Costeo por lote |
| 165 | `funcion/combos` | Combos y promociones con su costo real | Margen del combo |
| 166 | `funcion/ingenieria-menu` | Clasificar productos por popularidad y margen | Matriz de la carta |
| 167 | `funcion/precio-sugerido` | Sugerir precios según el margen objetivo | Sugerencia justificada |
| 168 | `funcion/pronostico-demanda` | Pronóstico simple por día de la semana | Pronóstico útil |
| 169 | `funcion/sugerencia-compras` | Lista de compras según stock y pronóstico | Lista generada |
| 170 | `funcion/costo-mano-obra` | Tiempo por preparación y costo laboral | Costo total real |
| 171 | `funcion/lotes-cafe` | Seguimiento por lote de café (origen, tueste, frescura) | Costo y frescura por lote |
| 172 | `funcion/metas` | Metas de ventas y ahorro | Avance visible |
| 173 | `funcion/accesibilidad` | Texto grande, alto contraste, uso con una mano | Accesible |
| 174 | `funcion/rendimiento-gama-baja` | Optimizar memoria y arranque en dispositivos de 4 GB | Arranque en menos de 5 s |

### Fase 12 · Lanzamiento (PR-175 a PR-180)

| PR | Rama | Objetivo y tareas | Terminado cuando |
|---|---|---|---|
| 175 | `funcion/pruebas-campo` | Checklist de 2 semanas de uso real en la cafetería | Errores críticos resueltos |
| 176 | `funcion/manual-usuario` | Manual para dueño y baristas (en la app y en `docs/`) | Manual completo |
| 177 | `funcion/manual-replica` | Guía para llevar el asistente a otro negocio | Guía completa |
| 178 | `funcion/auditoria-seguridad` | Revisión de permisos, cifrado y sandbox | Hallazgos resueltos |
| 179 | `funcion/apk-firmado` | Firma del APK y canal de actualización por archivo | APK distribuible |
| 180 | `version/1.0` | Notas de versión y fusión a `main` | **v1.0 publicada** |

---

## 17. Hitos y versiones

| Versión | Al terminar | Qué se puede hacer |
|---|---|---|
| v0.0.x | PR-014 | Proyecto base, compila |
| v0.0.5 | PR-030 | Chat con IA local en la tablet |
| **v0.1** | **PR-092** | **Uso real en la cafetería**: costos, ventas, recetas flexibles, Excel, fotos |
| v0.2 | PR-128 | Se construye a sí mismo |
| v0.3 | PR-144 | Mejora medible y entrenamiento mensual |
| v0.4 | PR-156 | Portátil: Docker, semilla y réplica |
| v0.5 | PR-174 | Expansión a otros rubros |
| v1.0 | PR-180 | Versión estable |

Después de la v1.0, las mejoras nacen sobre todo de las ramas `asistente/*` y de `experimento/*`.

---

## 18. Decisiones pendientes

1. **¿El barista puede ver las ganancias?** (por defecto, no).
2. **Moneda:** ¿solo bolivianos, o también USD?
3. **Nombre comercial y personalidad** del asistente (formal, cercano, breve).
4. **Notificaciones de auto-mejora:** ¿avisar cada cambio, o solo un resumen diario?
5. **¿Habrá PC taller desde el inicio,** o se agrega después?
6. **¿Repositorio público desde el día 1,** o privado hasta la v0.1?
