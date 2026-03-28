package ua.marchenko.fridgechef

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FridgeChefApplication

fun main(args: Array<String>) {
    runApplication<FridgeChefApplication>(*args)
}
