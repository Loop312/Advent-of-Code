package y2026

import println
import kotlin.time.measureTime

fun main() {
    var input: List<String>
    measureTime {
        println("Input Read Started")
        input = readInput("Day01")
    }.println("Input Read Finished: ")
    measureTime {
        println("PART 1 STARTED")
        part1(input)
    }.println("PART 1 TOOK: ")
    measureTime {
        println("PART 2: STARTED")
        part2(input)
    }.println("PART 2 TOOK: ")
}

private fun part1(input: List<String>) {
    val map = mutableMapOf<String, Long>()
    input.forEach { line ->
        map[line] = (map[line] ?: 0) + 1
    }
    val sortedMap = map.entries.sortedByDescending { it.value }
    val majorities = sortedMap.take(3)
    var product = 1L
    majorities.forEach {
        it.println()
        product *= it.key.toLong()
    }
    product.println("Answer 1: ")
}

private fun part2(input: List<String>) {
    val map = mutableMapOf<String, Long>()
    input.forEach { line ->
        map[line] = (map[line] ?: 0) + 1
    }
    val sortedMap = map.entries.sortedBy { it.value }
    val majorities = sortedMap.take(3)
    var product = 1L
    majorities.forEach {
        it.println()
        product *= it.key.toLong()
    }
    product.println("Answer 2: ")
}