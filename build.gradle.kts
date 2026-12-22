plugins {
    kotlin("jvm") version "2.0.21"
    id("application")
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

javafx {
    version = "21.0.5"
    modules("javafx.controls", "javafx.graphics")
}

application {
    // Points to Main.kt inside package com.example.app
    mainClass.set("com.example.app.MainKt")
}

kotlin {
    jvmToolchain(21)
}