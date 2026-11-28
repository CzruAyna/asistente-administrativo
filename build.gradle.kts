import io.gitlab.arturbosch.detekt.Detekt
import org.jlleitschuh.gradle.ktlint.KtlintExtension

plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.ktlint)
    alias(libs.plugins.detekt)
}

allprojects {
    group = "io.github.czruayna.asistente"
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    extensions.configure<KtlintExtension> {
        version.set("1.5.0")
        ignoreFailures.set(false)
        filter {
            exclude("**/build/**", "**/.gradle/**", "**/.herramientas/**")
        }
    }
}

detekt {
    toolVersion = libs.versions.detekt.get()
    buildUponDefaultConfig = true
    config.setFrom(files("configuracion/detekt.yml"))
    ignoreFailures = false
}

tasks.withType<Detekt>().configureEach {
    setSource(
        fileTree(rootDir) {
            include("**/*.kt")
            exclude("**/build/**", "**/.gradle/**", "**/.herramientas/**", "**/.git/**")
        },
    )
    jvmTarget = "17"
}

tasks.register("calidad") {
    group = "verification"
    description = "Verifica estilo Kotlin y análisis estático en todos los módulos."
    dependsOn(tasks.named("ktlintCheck"), tasks.named("detekt"))
    dependsOn(subprojects.map { "${it.path}:ktlintCheck" })
}
