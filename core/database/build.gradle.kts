plugins {
    alias(libs.plugins.runner.android.library)
}

android {
    namespace = "com.akmal.core.database"
}

dependencies {
    implementation(projects.core.domain)

}