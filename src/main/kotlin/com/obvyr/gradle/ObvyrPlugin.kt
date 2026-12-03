package com.obvyr.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPlugin
import org.gradle.api.tasks.testing.Test

class ObvyrPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        val extension = project.extensions.create("obvyr", ObvyrExtension::class.java)

        // Properties backed by an OBVYR_* env var deliberately have no convention:
        // a convention makes isPresent true, so the env var would never be read.
        // Their defaults live in ObvyrSubmitAction's resolve calls instead.
        extension.enabled.convention(true)

        project.plugins.withType(JavaPlugin::class.java) {
            project.tasks.withType(Test::class.java).configureEach { testTask ->
                val collector = ObvyrTestCollector()
                testTask.addTestListener(collector)
                testTask.addTestOutputListener(collector)
                @Suppress("UnstableApiUsage")
                testTask.notCompatibleWithConfigurationCache("Obvyr plugin v1")
                testTask.doLast {
                    ObvyrSubmitAction(
                        extension,
                        collector,
                        testTask.reports.junitXml.outputLocation.asFile.get(),
                        project.projectDir,
                        project.logger,
                    ).execute(testTask)
                }
            }
        }
    }
}
