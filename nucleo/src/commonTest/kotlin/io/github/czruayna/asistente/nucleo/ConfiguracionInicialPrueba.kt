package io.github.czruayna.asistente.nucleo

import kotlin.test.Test
import kotlin.test.assertFalse

class ConfiguracionInicialPrueba {
    @Test
    fun iniciaConInternetDeshabilitado() {
        assertFalse(ConfiguracionInicial().internetHabilitado)
    }
}
