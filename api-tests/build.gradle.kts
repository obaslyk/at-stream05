plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 5 (для тестов)
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // AssertJ (удобные проверки/ассерты)
    implementation("org.assertj:assertj-core:3.27.7")

    // REST Assured (HTTP-запросы к API)
    implementation("io.rest-assured:rest-assured:5.0.0")

    // JsonPath (для работы с JSON внутри ответов)
    implementation("io.rest-assured:json-path:5.0.0")

    // Jackson (парсинг/сериализация JSON)
    implementation("com.fasterxml.jackson.core:jackson-core:2.22.3")

    // Jackson (преобразование Java-объектов в JSON и обратно, например, для DTO)
    implementation("tools.jackson.core:jackson-databind:3.2.3")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.22.3")
}

tasks.test {
    useJUnitPlatform()
}
