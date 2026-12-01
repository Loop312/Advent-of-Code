package y2026

import println

fun main() {
    part1()
    part2()
}

private fun part1() {
    val input = readInput("Day01")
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

private fun part2() {
    val input = readInput("Day01")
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