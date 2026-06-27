plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
}

android {
  namespace = "com.trinaldi.writeon"
  compileSdk = 35

  kotlin {
    jvmToolchain(21)
  }

  defaultConfig {
    applicationId = "com.trinaldi.writeon"
    minSdk = 26
    targetSdk = 35
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    debug {
      buildConfigField(
        "String",
        "API_BASE_URL",
        "\"http://10.0.2.2:5000/graphql/\""
      )
    }

    release {
      isMinifyEnabled = true
      isShrinkResources = true

      buildConfigField(
        "String",
        "API_BASE_URL",
        "\"https://writeonapi.onrender.com/graphql/\""
      )
    }
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
  }

  buildFeatures {
    compose = true
    buildConfig = true
  }
}

dependencies {
  // Compose
  implementation(platform("androidx.compose:compose-bom:2026.01.00"))
  implementation("androidx.compose.ui:ui")
  implementation("androidx.compose.material3:material3")
  implementation("androidx.activity:activity-compose:1.10.0")
  implementation("androidx.compose.ui:ui-tooling-preview")
  debugImplementation("androidx.compose.ui:ui-tooling")

  // ViewModel + lifecycle no Compose
  implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.0")
  implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.0")

  // Navigation
  implementation("androidx.navigation:navigation-compose:2.9.0")

  // Retrofit + OkHttp
  implementation("com.squareup.retrofit2:retrofit:3.0.0")
  implementation("com.squareup.retrofit2:converter-gson:3.0.0")
  implementation("com.squareup.okhttp3:logging-interceptor:5.0.0")

  // Coroutines
  implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.1")

  // DataStore
  implementation("androidx.datastore:datastore-preferences:1.2.1")

  // test
  testImplementation("junit:junit:4.13.2")

  // Icons
  implementation("androidx.compose.material:material-icons-core")
  implementation("androidx.compose.material:material-icons-extended:1.7.8")
}
