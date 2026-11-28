package io.github.czruayna.asistente.nucleo

/** Valores de inicio. El control efectivo de red se implementará en su fase. */
data class ConfiguracionInicial(
    val nombreAplicacion: String = "Asistente Administrativo",
    val internetHabilitado: Boolean = false,
)
