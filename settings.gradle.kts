pluginManagement {
    plugins {
        val kotlinVersion: String by settings
        kotlin("jvm") version kotlinVersion
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "otusKotlin202505"

include("m1l1-first")
include("m1l2-basic")
include("m1l3-func")
includeBuild("ok-marketplace-be")
