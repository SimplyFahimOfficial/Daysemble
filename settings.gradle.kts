pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        providers.gradleProperty("robolectricRepository").orNull?.let { repositoryUrl ->
            exclusiveContent {
                forRepository { maven { url = uri(repositoryUrl) } }
                filter { includeGroup("org.robolectric") }
            }
        }
        mavenCentral()
    }
}

rootProject.name = "Daysemble"
include(":app")
include(":macrobenchmark")
