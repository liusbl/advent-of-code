package day07.initial

import java.io.File

fun main() {
    // Started: 2026-12-07 22:12
    // Paused: 2026-12-07 22:46
    // Started: 2026-12-07 23:42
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

    val locationList = parse(lines).toMutableList()

    var temp = 0
    loop@ while (true) {
        if (temp++ > 100) {
//            println()
            break
        }
        for (index in 0 until locationList.size) {
            val knownList = locationList.filterIsInstance<Location.Known>()
            locationList[index] = when (val location = locationList[index]) {
                is Location.Between -> {
                    val foundLeft = knownList.find { it.id == location.fromId }
                    val foundRight = knownList.find { it.id == location.toId }

                    if (foundLeft != null && foundRight != null) {
                        val (midX, midY) = findMidway(foundLeft.x, foundLeft.y, foundRight.x, foundRight.y)
                        Location.Known(
                            id = location.id,
                            x = midX,
                            y = midY
                        )
                    } else {
                        location
                    }
                }

                is Location.Relative -> {
                    val found = knownList.find { it.id == location.toId }
                    if (found != null) {
                        Location.Known(
                            id = location.id,
                            x = found.x + location.relativeX,
                            y = found.y + location.relativeY
                        )
                    } else {
                        location
                    }
                }

                is Location.Known -> {
                    location
                }
            }

            println("----------")
            println(locationList.joinToString(separator = "\n"))
            println("----------")
            if (knownList.size == locationList.size) {
                break@loop
            }
        }
    }
}

private fun findMidway(x1: Int, y1: Int, x2: Int, y2: Int): Pair<Int, Int> {
    val midX = (x1 + x2) / 2
    val midY = (y1 + y2) / 2
    return midX to midY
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
        val toId: String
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

            line.contains("is") && line.contains("from") -> {
                val (x, y) = parts[2].split(",")
                val relativeX = if (x.contains("+")) {
                    x.drop(1).toInt()
                } else {
                    x.drop(1).toInt() * -1
                }
                val relativeY = if (y.contains("+")) {
                    y.drop(1).toInt()
                } else {
                    y.drop(1).toInt() * -1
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