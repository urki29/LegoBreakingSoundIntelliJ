plugins {
    id("java")
    id("org.jetbrains.intellij") version "1.15.0"
}

group = "com.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

intellij {
    version.set("2023.1")
    type.set("IU")
    plugins.set(listOf("com.intellij.java"))
}

tasks {
    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }

    patchPluginXml {
        changeNotes.set("""
            <![CDATA[
            Plugin que reproduce un sonido cuando hay error en la ejecución del código.
            ]]>
        """.trimIndent())
    }
}
