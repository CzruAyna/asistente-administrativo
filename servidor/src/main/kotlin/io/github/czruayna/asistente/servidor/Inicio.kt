package io.github.czruayna.asistente.servidor

import io.github.czruayna.asistente.nucleo.ConfiguracionInicial

fun main() {
    val configuracion = ConfiguracionInicial()
    println("${configuracion.nombreAplicacion}: taller en preparación; no se abren conexiones.")
}
