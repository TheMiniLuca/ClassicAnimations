import org.gradle.api.tasks.Delete
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.publish.maven.MavenPublication

plugins {
    id("net.fabricmc.fabric-loom-remap")
    `maven-publish`
}

val modVersion = providers.gradleProperty("mod_version")
val mavenGroup = providers.gradleProperty("maven_group")
val archivesBaseName = providers.gradleProperty("archives_base_name")
val minecraftVersion = providers.gradleProperty("minecraft_version")
val loaderVersion = providers.gradleProperty("loader_version")
val fabricVersion = providers.gradleProperty("fabric_version")

version = modVersion.get()
group = mavenGroup.get()

base {
    archivesName.set(archivesBaseName)
}

dependencies {
    "minecraft"("com.mojang:minecraft:${minecraftVersion.get()}")
    "mappings"(loom.officialMojangMappings())
    "modImplementation"("net.fabricmc:fabric-loader:${loaderVersion.get()}")
    "modImplementation"("net.fabricmc.fabric-api:fabric-api:${fabricVersion.get()}")
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", minecraftVersion.get())
    inputs.property("loader_version", loaderVersion.get())

    filesMatching("fabric.mod.json") {
        expand(
            mapOf(
                "version" to project.version,
                "minecraft_version" to minecraftVersion.get(),
                "loader_version" to loaderVersion.get()
            )
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = archivesBaseName.get()
            from(components["java"])
        }
    }
}

val cleanStaleRunModJar = tasks.register<Delete>("cleanStaleRunModJar") {
    group = "fabric"
    description = "Removes stale packaged copies of this mod from run/mods before dev client launch."

    delete(fileTree(layout.projectDirectory.dir("run/mods")) {
        include("${archivesBaseName.get()}-*.jar")
    })
}

tasks.named("runClient") {
    dependsOn(cleanStaleRunModJar)
}
