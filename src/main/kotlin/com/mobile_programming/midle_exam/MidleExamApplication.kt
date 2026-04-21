package com.mobile_programming.midle_exam

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.boot.runApplication

import org.springframework.boot.runApplication
import org.springframework.context.annotation.ComponentScan

@SpringBootApplication
@EntityScan("com.mobile_programming.midle_exam.entity")
class MidleExamApplication

fun main(args: Array<String>) {
	runApplication<MidleExamApplication>(*args)
}