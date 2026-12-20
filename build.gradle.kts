plugins {
    java
}

group = "dev.xcrate"
version = "0.2.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = 21
}

tasks.register<JavaExec>("verifyOdds") {
    group = "verification"
    description = "Runs the standalone reward probability checks."
    dependsOn(tasks.testClasses)
    classpath = sourceSets.test.get().runtimeClasspath
    mainClass.set("dev.xcrate.RewardOddsSelfTest")
}

tasks.named("check") {
    dependsOn("verifyOdds")
}
