plugins {
    alias(libs.plugins.templateapp.android.library)
}

android {
    namespace = "eu.alexxdev.template.core.testing"
}

dependencies {
    implementation(project(":core:common"))

    api(libs.junit)
    api(libs.kotlinx.coroutines.test)
    api(libs.turbine)
}
