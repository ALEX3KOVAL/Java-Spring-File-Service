plugins {
    id("java")
}

group = "ru.alex3koval.fileService"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":domain"))

    compileOnly("org.projectlombok:lombok:1.18.38")
    annotationProcessor("org.projectlombok:lombok:1.18.38")
    implementation("software.amazon.awssdk:s3")
    implementation(platform("software.amazon.awssdk:bom:2.20.56"))
    implementation("io.projectreactor:reactor-core:3.4.40")
    implementation("org.json:json:20240303")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}