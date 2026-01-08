package com.plush.myplugin

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Desc:
 * @author lijt
 * Created on 2026/1/7
 * Email:tao351992257@163.com
 */
class MyStandalonePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        println("MyStandalonePlugin")
        val task = target.task("getBuildDir")
        task.doLast {
            println("build dir:${target.buildDir}")
        }
    }
}