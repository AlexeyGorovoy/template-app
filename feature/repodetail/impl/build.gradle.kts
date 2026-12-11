plugins {
    alias(libs.plugins.templateapp.feature.impl)
}

android {
    namespace = "eu.alexxdev.template.feature.repodetail.impl"
}

dependencies {
    implementation(project(":feature:repodetail:api"))
    implementation(project(":core:network"))
}
