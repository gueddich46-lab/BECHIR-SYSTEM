plugins { id("com.android.application") }
android {
    namespace = "com.bechir.system"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.bechir.system.ultra"
        minSdk = 26
        targetSdk = 34
        versionCode = 3
        versionName = "1.0.2"
    }
    val signingFile = System.getenv("ULTRA_KEYSTORE_PATH")
    if (!signingFile.isNullOrBlank()) {
        signingConfigs {
            create("ultraRelease") {
                storeFile = file(signingFile)
                storePassword = System.getenv("ULTRA_STORE_PASSWORD")
                keyAlias = System.getenv("ULTRA_KEY_ALIAS")
                keyPassword = System.getenv("ULTRA_KEY_PASSWORD")
            }
        }
        buildTypes {
            getByName("release") {
                signingConfig = signingConfigs.getByName("ultraRelease")
            }
        }
    }
}
