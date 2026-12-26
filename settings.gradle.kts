pluginManagement {
    repositories {
        google()
        // Google's official mirror of Maven Central. Central answers 429 (Too Many Requests) to CI runners;
        // what the mirror lacks still comes from mavenCentral().
        maven(url = "https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        gradlePluginPortal()
        maven(url = "https://jitpack.io")
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven(url = "https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        maven(url = "https://jitpack.io")
    }
}

rootProject.name = "AppDimens Ssps"
include(":app")
include(":library")
