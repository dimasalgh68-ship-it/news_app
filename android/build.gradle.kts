allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// Gunakan lokasi build standar agar tidak membingungkan Flutter
rootProject.layout.buildDirectory.value(rootProject.layout.projectDirectory.dir("build"))

subprojects {
    project.layout.buildDirectory.value(rootProject.layout.buildDirectory.dir(project.name).get())
}
subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}