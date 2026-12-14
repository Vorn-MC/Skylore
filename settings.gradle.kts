pluginManagement {
    repositories {
        // The runner cache can miss Kotlin artifacts from repo.maven.apache.org.
        val kotlinBuildToolsMirrors = listOf(
            "https://maven-central.storage-download.googleapis.com/maven2",
            "https://repo1.maven.org/maven2",
        )
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        maven {
            name = "NeoForged"
            url = uri("https://maven.neoforged.net/releases")
        }
        maven {
            name = "MinecraftForge"
            url = uri("https://maven.minecraftforge.net/")
        }
        kotlinBuildToolsMirrors.forEach { mirror ->
            maven(mirror) {
                content {
                    includeGroupAndSubgroups("org.jetbrains.kotlin")
                }
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        // The runner cache can miss Kotlin artifacts from repo.maven.apache.org.
        val kotlinBuildToolsMirrors = listOf(
            "https://maven-central.storage-download.googleapis.com/maven2",
            "https://repo1.maven.org/maven2",
        )
        kotlinBuildToolsMirrors.forEach { mirror ->
            maven(mirror) {
                content {
                    includeGroupAndSubgroups("org.jetbrains.kotlin")
                }
            }
        }
        mavenCentral()
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        maven {
            name = "NeoForged"
            url = uri("https://maven.neoforged.net/releases")
        }
        maven {
            name = "MinecraftForge"
            url = uri("https://maven.minecraftforge.net/")
        }
    }
}

rootProject.name = "skylore"
include(":core", ":fabric", ":neoforge", ":forge")
