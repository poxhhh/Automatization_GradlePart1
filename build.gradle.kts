plugins {
    id("java")
    id("java-gradle-plugin")
}

group = "ua.pr3"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

gradlePlugin {
    plugins {
        register("ua.pr3.report-plugin") {
            id = "report-plugin"
            implementationClass = "ua.pr3.ReportPlugin"
        }
    }
}

tasks.test {
    useJUnitPlatform()
}