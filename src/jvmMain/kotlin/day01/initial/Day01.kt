package day01.initial

import java.io.File

fun main() {
    // Started: 2026-12-01 12:51
    // Finished: 2026-12-01 13:00
    // Solution: 236505828
//    solvePart1()

    // Started: 2026-12-01 13:01
    // Finished: 2026-12-01 13:02
    // Solution: 275757876
    solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day01/input/input_part1_test.txt")
    val lines = input.readLines()

    val a = lines.sortedByDescending { line -> lines.count { it == line } }
        .distinct()
        .take(3)
        .fold(1) { acc, next -> acc * next.toInt() }


    println(a)

    val result = "result"

    println(result)
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day01/input/input.txt")
    val lines = input.readLines()

    val a = lines.sortedByDescending { line -> lines.count { it == line } }
        .distinct()
        .takeLast(3)
        .fold(1) { acc, next -> acc * next.toInt() }


    println(a)

    val result = "result"

    println(result)
}
