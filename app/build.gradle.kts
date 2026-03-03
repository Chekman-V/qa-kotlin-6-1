
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.otusdz28_1"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.otusdz28_1"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }


    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation ("junit:junit:4.13.2")
    testImplementation ("org.jetbrains.kotlin:kotlin-test")
    testImplementation ("org.jetbrains.kotlin:kotlin-test-junit")
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    testImplementation(libs.allure.junit5)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.assertj)
    testImplementation(libs.sqlite)
    testImplementation("io.mockk:mockk:1.13.8")
}

tasks.withType<Test>().configureEach {
    systemProperties(mapOf(
        "allure.results.directory" to layout.buildDirectory.dir("allure-results").get().asFile.absolutePath,
        "allure.link.tms.pattern" to "https://example.org/tms/%s",
        "allure.link.issue.pattern" to "https://example.org/issue/%s"
    ))
    systemProperty("junit.jupiter.extensions.autodetection.enabled", true)
}

tasks.register("allureReport", Exec::class) {
    group = "allure"
    description = "Generate Allure report"
    commandLine = listOf(
        "allure",
        "serve",
        layout.buildDirectory.dir("allure-results").get().asFile.absolutePath
    )
    dependsOn("test")
}
