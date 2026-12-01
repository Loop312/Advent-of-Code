package y2025

import println
import kotlin.time.measureTime

fun main() {
    val testInput = readInput("Day09_test")
    println(testInput)
    fun part1(input: List<String>): Int {
        return 0
    }
    measureTime {
        //TEST
        val testAnswer1 = part1(testInput)
        println(testAnswer1)
        //FINAL
        //Read the input from the `src/Day01.txt` file.
//        val input1 = readInput("Day09")
//        val answer1 = part1(input1)
//        println(answer1)
    }.println()



    fun part2(input: List<String>): Long {
        return 0
    }
    //TEST
//    val testAnswer2 = part2(testInput)
//    println(testAnswer2)
    //FINAL
//    val input2 = readInput("Day08")
//    val answer2 = part2(input2)
//    println(answer2)
}

private fun getSquare(first: List<Int>, second: List<Int>): Int {
    return (maxOf(second[0], first[0]) + 1 - minOf(first[0], second[0])) *
            (maxOf(second[1], first[1]) + 1 - minOf(first[1], second[1]))
}