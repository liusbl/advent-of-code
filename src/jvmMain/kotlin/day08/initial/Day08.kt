package day08.initial

import java.io.File

fun main() {
    // Started: 2026-12-08 16:00
    // Finished: 2026-12-08 16:16
    // Solution: qrchgnvjnqjhgnqr
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day08/input/input.txt")
    val lines = input.readLines()
    val seed = lines[0].split(" ").last()
    val startIndex = lines[1].split(" ").last().toInt()
    val length = lines[2].split(" ").last().toInt()

    var sequence = seed
    var letterCount = 1
    while (true) {
        println("LetterCount: $letterCount. Sequence: $sequence")
        val addition = sequence.drop(letterCount - 1).take(letterCount)

        sequence = sequence + addition.reversed()
        letterCount++

        if (sequence.length > startIndex + length) {
            break
        }
    }

    println("LetterCount: $letterCount. Sequence: $sequence")

    val result = sequence.substring(startIndex - 1, startIndex + length - 1)

    println(result)
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day08/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}
