package day06.initial

import java.io.File

fun main() {
    // Started: 13:42
    // Finished: 14:26
    // Solution:
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day06/input/input_part1_test.txt")
    val lines = input.readLines()

    /**
     * 7-8
     * 6-9,8
     * 1-4,6
     * 5-7,6,2
     * 9-2,4
     * 3-1
     * 8-3
     */

    // Repeat this until no more progress

    val connectionList = parse(lines)

    // Take those that have count=4 first

    val result = "result"

    println(result)
}

private data class Grid(
    val pointList: List<Point>
)

private data class Point(
    val x: Int,
    val y: Int,
    val id: Int
)

private data class Connection(
    val firstId: Int,
    val secondId: Int
)

private fun Grid.putConnectionOnGrid(connection: Connection): Grid {
    return if (pointList.isEmpty()) {
        // Put at 0,0 and 1,0
        copy(
            pointList = listOf(
                Point(0, 0, connection.firstId),
                Point(1, 0, connection.secondId)
            )
        )
    } else {
        // If not possible to connect, throw error
        pointList.find { point ->
            if (point.id == connection.firstId) {
                // connect second point
            } else if (point.id == connection.secondId) {
                // connect first point
            }

            false
        } ?: error("Not possible to connect. Investigate. Connection: $connection. Grid: $this.")

        this
    }
}

private fun Grid.toDisplayString() {
    // Not easy
}

private fun parse(list: List<String>): List<Connection> =
    list.flatMap { line ->
        val (idString, connectorListText) = line.split("-")
        val id = idString.toInt()
        val connectorList = connectorListText.split(",").map(String::toInt)

        connectorList.map { connector ->
            if (id < connector) {
                Connection(id, connector)
            } else if (connector < id) {
                Connection(connector, id)
            } else {
                error("Impossible connection to iself. Investigate. Line: $line. connector: $connector")
            }
        }
    }

/**
 * 7-8
 * 6-9,8
 * 1-4,6
 * 5-7,6,2
 * 9-2,4
 * 3-1
 * 8-3
 */

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day06/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}