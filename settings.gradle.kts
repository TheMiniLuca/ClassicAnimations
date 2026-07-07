pluginManagement {
    val loomVersion = providers.gradleProperty("loom_version").get()

    plugins {
        id("net.fabricmc.fabric-loom-remap") version loomVersion
    }

    repositories {
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        mavenCentral()
    }
}

rootProject.name = "animation"
