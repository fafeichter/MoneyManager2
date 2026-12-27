import org.springframework.boot.gradle.tasks.aot.ProcessAot
import org.springframework.boot.gradle.tasks.bundling.BootBuildImage
import org.springframework.boot.gradle.tasks.run.BootRun

plugins {
	java
	checkstyle
	jacoco
	alias(libs.plugins.spring.boot)
	alias(libs.plugins.spring.dependency.management)
	alias(libs.plugins.graalvm.native)
}

val isMacOsOnAppleSilicon = System.getProperty("os.name").lowercase().contains("mac") &&
	System.getProperty("os.arch") in setOf("aarch64", "arm64")

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter-security-oauth2-resource-server")
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation(libs.modelmapper)
	implementation(libs.opencsv)
	compileOnly("org.projectlombok:lombok")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	developmentOnly("org.springframework.boot:spring-boot-docker-compose")
	if (isMacOsOnAppleSilicon) {
		developmentOnly("io.netty:netty-resolver-dns-native-macos::osx-aarch_64")
	}
	runtimeOnly("com.mysql:mysql-connector-j")
	annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-actuator-test")
	testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
	testImplementation("org.springframework.boot:spring-boot-starter-security-oauth2-resource-server-test")
	testImplementation("org.springframework.boot:spring-boot-starter-security-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testImplementation("org.springframework.boot:spring-boot-testcontainers")
	testImplementation("org.testcontainers:testcontainers-junit-jupiter")
	testImplementation("org.testcontainers:testcontainers-mysql")
	testCompileOnly("org.projectlombok:lombok")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testAnnotationProcessor("org.projectlombok:lombok")
}

tasks.withType<Test> {
	useJUnitPlatform()
	reports {
		junitXml.required = true
	}
}

jacoco {
	toolVersion = libs.versions.jacoco.get()
}

tasks.test {
	finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
	dependsOn(tasks.test)
	reports {
		xml.required = true
		html.required = true
		csv.required = true
	}
	val csv = reports.csv.outputLocation
	val html = reports.html.outputLocation
	doLast {
		val rows = csv.get().asFile.readLines().drop(1).map { it.split(",") }
		val missed = rows.sumOf { it[7].toLong() }
		val covered = rows.sumOf { it[8].toLong() }
		val pct = Math.round(covered * 10000.0 / (missed + covered)) / 100.0
		html.get().file("coverage-summary.json").asFile
			.writeText("""{"total":{"lines":{"pct":$pct}}}""")
	}
	classDirectories.setFrom(files(classDirectories.files.map {
		fileTree(it) {
			exclude(
				"**/MoneyManagerApplication*",
				"**/model/jpa/**",
				"**/model/pdto/**"
			)
		}
	}))
}

// Copy the frontend assets into the backend resources.
val copyFrontendAssets = tasks.register<Copy>("copyFrontendAssets") {
	description = "Copies compiled frontend assets into the backend static resources"

	from(project(":frontend").projectDir.resolve("dist/browser"))
	into(layout.buildDirectory.dir("frontend-assets/static"))

	mustRunAfter(":frontend:npmBuild")
}

tasks.bootJar {
	from(copyFrontendAssets) {
		into("BOOT-INF/classes/static")
	}
}

tasks.named<BootBuildImage>("bootBuildImage") {
	imageName = "moneymanager:latest"
	buildpacks = listOf(
		"urn:cnb:builder:paketo-buildpacks/java-native-image",
		"paketobuildpacks/health-checker:latest"
	)
	environment.put(
		"BP_NATIVE_IMAGE_BUILD_ARGUMENTS",
		$$"""--initialize-at-run-time=sun.security.util.Password$ConsoleHolder"""
	)
	environment.put("BP_HEALTH_CHECKER_ENABLED", "true")
	docker {
		imagePlatform = "linux/amd64"
	}
}

checkstyle {
	toolVersion = libs.versions.checkstyle.get()
	configFile = file("config/checkstyle/checkstyle.xml")
	maxWarnings = 0
}

tasks.withType<Checkstyle>().configureEach {
	classpath = files()
	exclude { it.file.path.contains("/build/generated/") }
}

tasks.named<BootRun>("bootRun") {
	jvmArgs("--enable-native-access=ALL-UNNAMED")
}

tasks.withType<ProcessAot>().configureEach {
	args("--spring.profiles.active=prod,native")
}