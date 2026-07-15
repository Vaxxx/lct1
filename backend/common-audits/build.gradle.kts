plugins {
	`java-library`
	id("io.spring.dependency-management")
}

group = "ng.com.createsoftware"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}


dependencies {
	implementation(project(":backend:common-response"))

	implementation(project(":backend:common-exception"))

	implementation(project(":backend:common-events"))
	implementation(libs.spring.boot.security)
//	implementation(project(":backend:common-security"))
	implementation(libs.spring.boot.jpa)
//	implementation("org.springframework.boot:spring-boot-starter-data-jpa:3.5.0")
//	implementation("org.springframework:spring-context:6.2.7")
	implementation(libs.spring.context)
	runtimeOnly(libs.postgresql)
	compileOnly(libs.lombok)
	annotationProcessor(libs.lombok)
}

tasks.test {
	useJUnitPlatform()
}
