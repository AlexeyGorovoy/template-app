plugins {
    alias(libs.plugins.templateapp.feature.impl)
}

android {
    namespace = "eu.alexxdev.template.feature.repolist.impl"
}

dependencies {
    implementation(project(":feature:repolist:api"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))
}
