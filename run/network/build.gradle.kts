plugins {
    alias(libs.plugins.runner.android.library)
}

android {
    namespace = "com.akmal.run.network"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.data)
}