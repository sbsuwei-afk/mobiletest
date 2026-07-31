plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.mobiletest.myapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.mobiletest.myapplication"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {

        }
    }
    kotlin {
        jvmToolchain(17) // 自动设置 Java 17 兼容性
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    //基础库
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.multidex)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.androidx.preference.ktx)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(project(":JetpackMvvm"))
    //lottie动画
    implementation(libs.lottie)
    implementation(libs.okhttp) //必须
    implementation(libs.rxhttp)
    ksp(libs.rxhttp.compiler)

    //retrofit示例(me.hgj.jetpackmvvm.demo.app.core.net.retrofit 包中)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
}