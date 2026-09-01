plugins {
    kotlin("jvm") version "2.1.20"
    application
}

group = "com.example"
version = "1.0"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(17)
}

sourceSets {
    main {
        kotlin.srcDirs("src/main/java")
    }
}

application {
    mainClass.set("com.example.kotlinassignment2.MainKt")
}
