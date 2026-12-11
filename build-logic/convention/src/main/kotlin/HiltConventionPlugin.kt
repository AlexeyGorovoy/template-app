import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Hilt with its compiler running through KSP. */
class HiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.google.devtools.ksp")
        pluginManager.apply("com.google.dagger.hilt.android")

        dependencies {
            add("implementation", libs.lib("hilt-android"))
            add("ksp", libs.lib("hilt-compiler"))

            // Hilt bundles a Kotlin metadata reader that can lag behind the Kotlin version
            // in use. Supplying the matching one keeps Hilt working on the newest Kotlin.
            add("ksp", libs.lib("kotlin-metadata-jvm"))
            add("annotationProcessor", libs.lib("kotlin-metadata-jvm"))
        }
    }
}
