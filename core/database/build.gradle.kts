plugins {
    alias(libs.plugins.templateapp.android.library)
    alias(libs.plugins.templateapp.hilt)
    alias(libs.plugins.room)
}

android {
    namespace = "eu.alexxdev.template.core.database"
}

room3 {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    api(libs.androidx.room.runtime)
    implementation(libs.androidx.sqlite.bundled)
    ksp(libs.androidx.room.compiler)
}
