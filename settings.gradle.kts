pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "BOB News Studio"
include(":app")
include(":core:common")
include(":core:ui")
include(":core:data")
include(":core:domain")
include(":feature:dashboard")
include(":feature:editor")
include(":feature:templates")
include(":feature:brandkit")
include(":feature:export")
