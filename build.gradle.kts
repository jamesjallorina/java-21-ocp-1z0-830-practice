plugins {
    java
}

group = "io.github.jamesjallorina"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.11.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "failed", "skipped")
    }
}

// Run any single class:
//   ./gradlew runClass -PmainClass=ocp.values.datetime.LocalDateExamples
tasks.register<JavaExec>("runClass") {
    group = "application"
    description = "Runs the class given by -PmainClass=<fully.qualified.Name>"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = providers.gradleProperty("mainClass")
}
