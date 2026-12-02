package day02.initial

import java.io.File

fun main() {
    // Started: 2026-12-02 17:04
    // Finished: 2026-12-02 17:14
    // Solution: 3492
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day02/input/input.txt")

    val program = input.readLines()[0]
    var programIndex = 0

    val section = "roygbv"
    var sectionIndex = 0

    var distance = 0

    program.forEach { letter ->
        do {
            if (sectionIndex + 1 > section.length - 1) {
                sectionIndex = 0
            } else {
                sectionIndex++
            }

            distance++
        } while (section[sectionIndex] != letter)

        programIndex++
    }

    val result = distance

    println(result)
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day02/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}
