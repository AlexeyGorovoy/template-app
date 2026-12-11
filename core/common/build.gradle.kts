plugins {
    alias(libs.plugins.templateapp.android.library)
    alias(libs.plugins.templateapp.hilt)
}

android {
    namespace = "eu.alexxdev.template.core.common"
}

dependencies {
    api(libs.kotlinx.coroutines.android)
    api(libs.timber)
}
