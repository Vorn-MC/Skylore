import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.moddev)
    alias(libs.plugins.kotlin)
}

base {
    archivesName.set(providers.gradleProperty("archives_base_name").get() + "-neoforge")
}

neoForge {
    version = libs.versions.neoforge.get()

    runs {
        register("client") {
            client()
        }
        register("server") {
            server()
        }
    }

    mods {
        register("examplemod") {
            sourceSet(sourceSets.main.get())
            sourceSet(project(":core").sourceSets["main"])
        }
    }
}

dependencies {
    implementation(project(":core"))
    implementation(kotlin("stdlib"))
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_25
    }
}

tasks.processResources {
    inputs.property("version", version)
    inputs.property("minecraft_version", providers.gradleProperty("minecraft_version").get())
    filesMatching("META-INF/neoforge.mods.toml") {
        expand(
            "version" to version,
            "minecraft_version" to providers.gradleProperty("minecraft_version").get()
        )
    }
}

tasks.jar {
    from(rootProject.file("LICENSE")) {
        rename { "${it}_${project.name}" }
    }
}
