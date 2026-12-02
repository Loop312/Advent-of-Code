package y2026

import println
import kotlin.time.measureTime


fun main()  {
    var input: List<String>
    measureTime {
        println("Input Read Started")
        input = readInput("Day02")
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

private fun part1(input : List<String>) {
    var distance = 0
    val str = "roygbv"
    var index1: Int
    var index2 = 0
    input[0].forEach { instruction ->
        index1 = index2
        index2 = str.indexOf(instruction)
        val step = (index2 - index1 + str.length) % str.length
        distance += if (step != 0) step else str.length
    }
    distance.println("Answer 1: ")
}

private fun part2(input : List<String>) {
    var distance = 0
    val str = "roygbv"
    val grouped = input[0].groupingBy { it }.eachCount()
    var offset = str.length //offset of char, moves down if char doesn't exist
//    grouped.println("Grouped: ")
    //r + oygbv.reversed()
    (str.first() + str.drop(1).reversed()).forEach {
        grouped[it]?.let { count ->
            distance += (str.length*(count - 1)) + offset
            offset = str.length - 1
        } ?: offset--
    }
    distance.println("Answer 2: ")
}

//can probably improve readability/optimize with a ?.let statement
@Suppress("Unused")
private fun part2Unoptimized(input : List<String>) {
    var distance = 0
    val str = "roygbv"
    val grouped = input[0].groupingBy { it }.eachCount()
    var offset = str.length //offset of char, moves down if char doesn't exist
//    grouped.println("Grouped: ")
    //r + oygbv.reversed()
    (str.first() + str.takeLast(str.length - 1).reversed()).forEach {
//        it.println("char: ")
        //dist goes up by length*number of specific char
        distance += str.length*((grouped[it] ?: 1) -1)
        //when char exists you can add the offset
        if (grouped[it] != null) {
            distance += offset
            offset = str.length - 1
        } else offset-- //if it doesn't exist, the offset will move to the next char
        distance.println("dist: ")
    }
    distance.println("Answer 2: ")
}