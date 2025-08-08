package com.kodeforum

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KodeForumApiApplication

fun main(args: Array<String>) {
	runApplication<KodeForumApiApplication>(*args)
}
