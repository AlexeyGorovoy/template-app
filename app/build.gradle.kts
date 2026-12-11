plugins {
    alias(libs.plugins.templateapp.android.application)
    alias(libs.plugins.templateapp.android.compose)
    alias(libs.plugins.templateapp.hilt)
}

android {
    namespace = "eu.alexxdev.template"

    defaultConfig {
        applicationId = "eu.alexxdev.template"
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
}

dependencies {
    implementation(project(":feature:repolist:api"))
    implementation(project(":feature:repolist:impl"))

    implementation(project(":feature:repodetail:api"))
    implementation(project(":feature:repodetail:impl"))

    implementation(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
}
