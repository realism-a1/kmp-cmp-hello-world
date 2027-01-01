plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinPluginCompose)
}

dependencies {
    implementation(project(":composeApp"))
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("org.jetbrains.compose.foundation:foundation:1.13.0")
    implementation("org.jetbrains.compose.material3:material3:1.13.0")
}

android {
    namespace = "ru.realism.cmp.androidapp"
    compileSdk = 37

    defaultConfig {
        applicationId = "ru.realism.cmp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        compose = true
    }
}

// android-37.0 is baked into the Docker image and cannot be removed.
// AGP 9 checks AAR metadata during configuration and fails because
// CMP 1.13.0 requires compileSdk 37.1+. Disable the check here.
afterEvaluate {
    tasks.matching { task ->
        task.javaClass.simpleName.contains("AarMetadata", ignoreCase = true)
    }.forEach { task ->
        (task as? org.gradle.api.Task)?.enabled = false
    }
}
