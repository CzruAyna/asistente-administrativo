plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("io.github.czruayna.asistente.servidor.InicioKt")
}

dependencies {
    implementation(project(":nucleo"))
    implementation(libs.ktor.servidor.nucleo)
    implementation(libs.ktor.servidor.netty)
    testImplementation(libs.kotlin.test)
}
