plugins {
    alias(libs.plugins.runner.android.library)
}

android {
    namespace = "com.akmal.core.data"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.database)
    implementation(libs.timber)
}