plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    api(libs.kotlinx.serialization.json)
    testImplementation(libs.junit)
}

// Multiple integration agents may verify the shared checkout at the same time. Gradle's default
// test result directory is destructive at task start, so an overlapping invocation can delete the
// active worker's in-progress-results file. Opt into a unique result root with
// -PisolatedTestRunId=<stable-id> when running shared-tree verification.
providers.gradleProperty("isolatedTestRunId").orNull?.let { runId ->
    val safeRunId = runId.replace(Regex("[^A-Za-z0-9._-]"), "_")
    tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
        binaryResultsDirectory.set(layout.buildDirectory.dir("test-results/$name-$safeRunId/binary"))
        reports.junitXml.outputLocation.set(layout.buildDirectory.dir("test-results/$name-$safeRunId"))
        reports.html.outputLocation.set(layout.buildDirectory.dir("reports/tests/$name-$safeRunId"))
    }
}

tasks.register<JavaExec>("exportPcgenSpellCatalog") {
    group = "verification"
    description = "Export the resolved Grimlore ordinary and mythic spell catalogs for PCGen auditing."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.grimlore.app.tools.PcgenSpellCatalogExporter")
    args(
        providers.gradleProperty("pcgenSpellOutput")
            .orElse(layout.buildDirectory.file("reports/pcgen/grimlore_spell_catalog.json").map { it.asFile.absolutePath })
            .get(),
    )
}

tasks.register<JavaExec>("exportArchetypeMechanicsCandidates") {
    group = "verification"
    description = "Export reviewed-form candidate mechanics and the unsupported-family queue for all archetypes."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.grimlore.app.tools.ArchetypeMechanicsCandidateExporterKt")
    args(
        providers.gradleProperty("archetypeMechanicsOutput")
            .orElse(layout.buildDirectory.file("reports/archetypes/mechanics-candidates.json").map { it.asFile.absolutePath })
            .get(),
    )
}

tasks.register<JavaExec>("exportArchetypeReplacementScopeCandidates") {
    group = "verification"
    description = "Find recurring class features imported as overly broad global archetype removals."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.grimlore.app.tools.ArchetypeReplacementScopeAuditorKt")
    args(
        providers.gradleProperty("archetypeReplacementScopeOutput")
            .orElse(layout.buildDirectory.file("reports/archetypes/replacement-scope-candidates.json").map { it.asFile.absolutePath })
            .get(),
    )
}
