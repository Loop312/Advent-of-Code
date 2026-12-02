package y2026

import println
import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.time.measureTime

/**
 * Reads lines from the given input txt file.
 */
internal fun readInput(name: String) = Path("src/y2026/$name.txt").readText().trim().lines()

internal fun scaffold(
    day: Int,
    part1: (List<String>) -> Unit,
    part2: (List<String>) -> Unit
) {
    var input: List<String>
    measureTime {
        println("Input Read Started")
        input = readInput("Day${day.toString().padStart(2, '0')}")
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