// Root build — all plugins declared with apply false to ensure
// a shared plugin classpath across modules (Gradle ClassLoader fix).
// Versions are managed in gradle/libs.versions.toml.
plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kotlinPluginCompose) apply false
    alias(libs.plugins.androidKmpLibrary) apply false
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.compose) apply false
}
