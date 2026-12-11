plugins {
    alias(libs.plugins.templateapp.android.library)
    alias(libs.plugins.templateapp.hilt)
}

android {
    namespace = "eu.alexxdev.template.core.network"

    defaultConfig {
        buildConfigField("String", "BASE_URL", "\"https://api.github.com/\"")
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation(project(":core:common"))

    api(libs.retrofit)
    api(libs.kotlinx.serialization.json)

    implementation(libs.retrofit.converter.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)
}
