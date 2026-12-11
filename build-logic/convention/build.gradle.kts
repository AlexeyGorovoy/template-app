plugins {
    `kotlin-dsl`
}

group = "eu.alexxdev.template.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "templateapp.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "templateapp.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidCompose") {
            id = "templateapp.android.compose"
            implementationClass = "AndroidComposeConventionPlugin"
        }
        register("hilt") {
            id = "templateapp.hilt"
            implementationClass = "HiltConventionPlugin"
        }
        register("featureApi") {
            id = "templateapp.feature.api"
            implementationClass = "FeatureApiConventionPlugin"
        }
        register("featureImpl") {
            id = "templateapp.feature.impl"
            implementationClass = "FeatureImplConventionPlugin"
        }
    }
}
