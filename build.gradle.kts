plugins {
    base
    alias(libs.plugins.kotlin) apply false
}

allprojects {
    group = rootProject.providers.gradleProperty("maven_group").get()
    version = rootProject.providers.gradleProperty("mod_version").get()
}
