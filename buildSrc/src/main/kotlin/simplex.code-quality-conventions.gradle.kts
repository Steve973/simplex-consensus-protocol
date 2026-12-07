import org.gradle.jvm.toolchain.JavaToolchainService
//import com.github.spotbugs.snom.Confidence
//import com.github.spotbugs.snom.Effort
//import com.github.spotbugs.snom.SpotBugsTask

plugins {
    checkstyle
    jacoco
//    id("com.github.spotbugs")
}

checkstyle {
    toolVersion = "14.5.0"
    configFile = file("${rootProject.projectDir}/project-resources/checkstyle/checkstyle.xml")
}

val checkstyleToolchains = extensions.getByType<JavaToolchainService>()

tasks.withType<Checkstyle>().configureEach {
    javaLauncher.set(checkstyleToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(21))
    })
}

tasks.named("test") {
    finalizedBy("jacocoTestReport")
}

tasks.withType<JacocoReport> {
    reports {
        xml.required = true
        html.required = true
        html.outputLocation = layout.buildDirectory.dir("reports/jacoco")
    }
    dependsOn("test")
}

//tasks.withType<SpotBugsTask>().configureEach {
//    launcher.set(checkstyleToolchains.launcherFor {
//        languageVersion.set(JavaLanguageVersion.of(21))
//    })
//    showStackTraces.set(true)
//}

//spotbugs {
//    toolVersion = "4.10.5"
//    effort = Effort.MAX
//    reportLevel = Confidence.DEFAULT
//    excludeFilter = rootProject.file("project-resources/spotbugs/spotbugs-exclude.xml")
//}

//tasks.named<SpotBugsTask>("spotbugsMain") {
//    reports.create("html") {
//        required = true
//        outputLocation = layout.buildDirectory.file("reports/spotbugs/spotbugs.html")
//        setStylesheet("fancy-hist.xsl")
//    }
//}

//tasks.named<SpotBugsTask>("spotbugsTest") {
//    reports.create("html") {
//        required = true
//        outputLocation = layout.buildDirectory.file("reports/spotbugs/spotbugs-test.html")
//        setStylesheet("fancy-hist.xsl")
//    }
//}
