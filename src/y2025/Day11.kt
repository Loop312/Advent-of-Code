package y2025

import println
import kotlin.time.measureTime

fun main() {
    val testInput = readInput("Day09_test")
    println(testInput)
    fun part1(input: List<String>): Int {
        val parsedInput = input.map { line ->
            line.split(',').map {
                it.toInt()
            }
        }

        var lowX = parsedInput[0]
        var highX = parsedInput[0]
        var lowY = parsedInput[0]
        var highY = parsedInput[0]


        for (line in parsedInput) {
            if (lowX[0] > line[0]) {
                lowX = line
            } else if (lowX[0] == line[0] && lowX[1] > line[1]) {
                lowX = line
            }

            if (highX[0] < line[0]) {
                highX = line
            } else if (highX[0] == line[0] && highX[1] < line[1]) {
                highX = line
            }

            if (lowY[1] > line[1]) {
                lowY = line
            } else if (lowY[1] == line[1] && lowY[0] > line[0]) {
                lowY = line
            }

            if (highY[1] < line[1]) {
                highY = line
            } else if (highY[1] == line[1] && highY[0] < line[0]) {
                highY = line
            }
        }

        lowX.println()
        highX.println()
        lowY.println()
        highY.println()

        return maxOf(
            getSquare(lowX, highX),
            getSquare(lowX, lowY),
            getSquare(lowX, highY),
            getSquare(highX, lowY),
            getSquare(highX,highY),
            getSquare(lowY, highY)
        )
    }
    //TEST
//    measureTime {
//        val testAnswer1 = part1(testInput)
//        println(testAnswer1)
//    }.println()
    //FINAL
    //Read the input from the `src/Day01.txt` file.
    measureTime {
        val input1 = readInput("Day09")
        val answer1 = part1(input1)
        println(answer1)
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