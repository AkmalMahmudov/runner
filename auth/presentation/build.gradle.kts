plugins {
    alias(libs.plugins.runner.android.feature.ui)
}

android {
    namespace = "com.akmal.auth.presentation"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.auth.domain)
}