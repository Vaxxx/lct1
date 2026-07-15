pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }

    plugins {
        id("org.springframework.boot") version "3.5.0"
        id("io.spring.dependency-management") version "1.1.7"
    }
}

rootProject.name = "lct"

include(
    "backend:common-response",
    "backend:common-security",
    "backend:common-audits",
    "backend:common-exception",
    "backend:common-events",
    "backend:common-validation",



    "backend:auth-service",
    "backend:memberservice",
    "backend:api-gateway",
    )

dependencyResolutionManagement {

    repositories {
        mavenCentral()
    }

}
