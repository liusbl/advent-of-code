package day07.initial

import java.io.File

fun main() {
    // Started: 2026-12-07 22:12
    // Finished:
    // Solution:
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day07/input/input_part1_test.txt")
    val lines = input.readLines()

    val locationList = parse(lines)

    println(locationList.joinToString(separator = "\n"))
}

private sealed interface Location {
    val id: String

    data class Known(
        override val id: String,
        val x: Int,
        val y: Int
    ) : Location

    data class Relative(
        override val id: String,
        val relativeX: Int,
        val relativeY: Int,
        val to: String
    ) : Location

    data class Between(
        override val id: String,
        val fromId: String,
        val toId: String
    ) : Location
}

private fun parse(lines: List<String>): List<Location> {
    return lines.map { line ->
        val parts = line.split(" ")
        when {
            line.contains("is at") -> {
                val (x, y) = parts.last().split(",").map { it.toInt() }
                Location.Known(id = parts[0], x = x, y = y)
            }

            line.contains("is between") -> {
                val fromId = parts[3]
                val toId = parts[5]
                Location.Between(id = parts[0], fromId = fromId, toId = toId)
            }

            line.contains("is") -> {
                val (x, y) = parts[2].split(",")
                val relativeX = if (x.contains("+")) {
                    x.drop(1).toInt()
                } else {
                    x.drop(1).toInt() * -1
                }
                val relativeY = if (x.contains("+")) {
                    x.drop(1).toInt()
                } else {
                    x.drop(1).toInt() * -1
                }
                Location.Relative(id = parts[0], relativeX, relativeY, parts.last())
            }

            else -> error("Undefined line behavior: $line")
        }
    }
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day07/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}