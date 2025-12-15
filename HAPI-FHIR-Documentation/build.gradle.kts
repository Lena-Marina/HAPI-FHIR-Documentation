plugins {
    kotlin("jvm") version "2.2.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // funktionierende Versionen von HAPI FHIR aus Maven Central
    implementation("ca.uhn.hapi.fhir:hapi-fhir-base:7.6.1")
    implementation("ca.uhn.hapi.fhir:hapi-fhir-structures-r4:7.6.1")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17) //17 ist die neueste Version, die HAPI FHIR 7.x unterstützt
}
