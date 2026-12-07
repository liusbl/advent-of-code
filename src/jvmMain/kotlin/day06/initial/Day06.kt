package day06.initial

import util.set
import java.io.File

fun main() {
    // Started: 2026-12-06 13:42
    // Paused: 2026-12-06 14:26
    // Started: 2026-12-06 23:25
    // Started: 2026-12-07 02:06
    // Solution:
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day06/input/input.txt")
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

    val connectionList = parse(lines)

    println(connectionList.joinToString(separator = "\n"))

    // Just find connected squares and start drawing those.

    // I observed that id=1 has 4 connectors on left side, so that's easy to start with.
    // 1 connects with 366, 623, 1167 and 1544.
    // I need to find the correct corner, therefore I need to search for a connection
    //   between two of those four numbers.

    val ones = connectionList.take(4)

    var grid = Grid(emptyList())

    grid = grid.putSquareOnGrid(ones)

    println(grid.toDisplayString())

//    val oneConnectors = ones.map { it.secondId }

//    val a = oneConnectors[0]
//    val aCon = connectionList.find {
//        if (it.firstId == 1) false
//
//        it.firstId == a || it.secondId == a
//    }
//
//    oneConnectors.forEach { oneConnector ->
////        if ()
//    }

    connectionList.findSquare()


    val result = "result"

//    println(result)



//    1 3  1 2  2 1  3 1  2 4  3 4  4 3  4 2
//    2 4  3 4  4 3  4 2  1 3  1 2  2 1  3 1

//    println(
//        grid.putSquareOnGrid(
//            listOf(
//                Connection(3, 4),
//                Connection(1, 2),
//                Connection(2, 4),
//                Connection(1, 3),
//            )
//        )
//            .putSquareOnGrid(
//                listOf(
//                    Connection(4, 5),
//                    Connection(5, 6),
//                    Connection(3, 4),
//                    Connection(3, 6),
//                )
//            )
//            .toDisplayString()
//    )
//
//    println(
//        grid.putSquareOnGrid(
//            listOf(
//                Connection(1, 3),
//                Connection(1, 2),
//                Connection(2, 4),
//                Connection(3, 4),
//            )
//        ).toDisplayString()
//    )
//
//    println(
//        grid.putSquareOnGrid(
//            listOf(
//                Connection(1, 3),
//                Connection(3, 4),
//                Connection(1, 2),
//                Connection(2, 4),
//            )
//        ).toDisplayString()
//    )
//
//    println(
//        grid.putSquareOnGrid(
//            listOf(
//                Connection(2, 4),
//                Connection(1, 3),
//                Connection(3, 4),
//                Connection(1, 2),
//            )
//        ).toDisplayString()
//    )
//
//    println(
//        Grid(
//            listOf(
//                Point(-1, -2, 5),
//                Point(2, 3, 6)
//            )
//        ).toDisplayString()
//    )

//    println(
//        emptyList<String>()
//            .setText(1, 1, 2, 3, "ABC")
//            .setText(3, 2, 2, 3, "BB")
//            .joinToString("\n")
//    )
}

private fun List<Connection>.findSquare(firstConnected: Int, secondConnected: Int): List<Connection> {
    this.forEach { connection ->



//        if (connection != Connection(firstConnected, secondConnected) &&
//            connection.firstId == firstConnected ||
//
//            )
    }
    return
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

/**
 * connectionList size must be 4
 * they must be pre-verified to be connected via a square
 * they must be connected in two points to an already added square (or the grid must be empty)
 */
@Suppress("DuplicatedCode")
private fun Grid.putSquareOnGrid(connectionList: List<Connection>): Grid {
    return if (pointList.isEmpty()) {
        // Put at 0,0 -- 0,1 -- 1,0 -- 1,0

        val firstConnection = connectionList[0]
        val point1 = Point(
            x = 0,
            y = 0,
            id = firstConnection.firstId
        )

        val point2 = Point(
            x = 1,
            y = 0,
            id = firstConnection.secondId
        )

        val point3Connection = connectionList.first {
            it != firstConnection &&
                    (it.firstId == firstConnection.firstId ||
                            it.secondId == firstConnection.firstId)
        }

        val point3Id = if (point3Connection.firstId == firstConnection.firstId) {
            point3Connection.secondId
        } else {
            point3Connection.firstId
        }

        val point3 = Point(
            x = 0,
            y = 1,
            id = point3Id
        )

        val allInputIds = connectionList.flatMap { listOf(it.firstId, it.secondId) }
        val allResultIds = listOf(point1, point2, point3).map { it.id }

        val point4 = Point(
            x = 1,
            y = 1,
            id = allInputIds.first { !allResultIds.contains(it) }
        )
        copy(
            pointList = listOf(
                point1, point2, point3, point4
            )
        )
    } else {
        // Find possible square start
        // Should always be 2
        val (point1, point2) = pointList.filter { point ->
            connectionList.any { it.firstId == point.id || it.secondId == point.id }
        }

        val point4Connection = connectionList.first {
            it.firstId != point1.id && it.secondId != point1.id
        }

        val point4Id = if (point4Connection.firstId == point2.id) {
            point4Connection.secondId
        } else {
            point4Connection.firstId
        }

        val allInputIds = connectionList.flatMap { listOf(it.firstId, it.secondId) }
        val allResultIds = listOf(point1.id, point2.id, point4Id)
        val point3Id = allInputIds.first { !allResultIds.contains(it) } // TODO

        // Now need to put point4 orthogonally from point1, with respect of point2

        // 1       1 || 2 4   4 2 || 1 2     4 || 2 1   4
        // 2 4   4 2 || 1       1 ||   4   1 2 || 4     2 1

        val point3: Point
        val point4: Point

        if (point1.x == point2.x) {
            val commonX = point1.x
            val rightPoint3 = Point(x = commonX + 1, y = point1.y, id = point3Id)
            if (pointList.any { it.x == rightPoint3.x && it.y == rightPoint3.y }) {
                val leftPoint3 = Point(x = commonX - 1, y = point1.y, id = point3Id)
                point3 = leftPoint3

                val leftPoint4 = Point(x = commonX - 1, y = point2.y, id = point4Id)
                point4 = leftPoint4
            } else {
                point3 = rightPoint3

                val rightPoint4 = Point(x = commonX + 1, y = point2.y, id = point4Id)
                point4 = rightPoint4
            }
        } else if (point1.y == point2.y) {
            val commonY = point1.y
            val downPoint3 = Point(x = point1.x, y = commonY - 1, id = point3Id)
            if (pointList.any { it.x == downPoint3.x && it.y == downPoint3.y }) {
                val upPoint3 = Point(x = point1.x, y = commonY + 1, id = point3Id)
                point3 = upPoint3

                val upPoint4 = Point(x = point2.x, y = commonY + 1, id = point4Id)
                point4 = upPoint4
            } else {
                point3 = downPoint3

                val downPoint4 = Point(x = point2.x, y = commonY - 1, id = point4Id)
                point4 = downPoint4
            }
        } else {
            error(
                "Either x or y must be the same, otherwise this is not a square. " +
                        "pointList: $pointList. connectionList: $connectionList"
            )
        }

        copy(pointList = (pointList + listOf(point3, point4)).distinct())
    }
}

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

private fun Grid.toDisplayString(): String {
    // Normalize point list to start at 0,0

    val minX = pointList.minBy { it.x }.x
    val minY = pointList.minBy { it.y }.y
    val min = minOf(minX, minY)

    val normalizedPointList = pointList.map { point ->
        point.copy(x = point.x - min, y = point.y - min)
    }
    println("BEFORE: $pointList")
    println("AFTER: $normalizedPointList")

    val lines = normalizedPointList.fold(emptyList<String>()) { acc, next ->
        acc.setText(next.x, next.y, 3, 4, next.id.toString())
    }

    return "----\n" + lines.joinToString(separator = "\n")
}

private fun List<String>.setText(
    x: Int,
    y: Int,
    separatorSize: Int,
    maxTextSize: Int,
    text: String
): List<String> {
    val lines = this
    return if (y > lines.size - 1) {
        // Add more empty lines
        val additionalLines = List(y - (lines.size - 1)) {
            "${"X".repeat(maxTextSize)}${" ".repeat(separatorSize)}".repeat(10000)
        }
        val newLines = additionalLines + lines
        val indexY = newLines.size - y - 1

        val line = newLines[indexY]
        val paddedText = text.padStart(maxTextSize, '0')
        val indexX = (maxTextSize + separatorSize) * x
        val newLine =
            line.replaceRange(startIndex = indexX, endIndex = indexX + paddedText.length, replacement = paddedText)
        newLines.set(indexY, newLine)
    } else {
        val indexY = lines.size - y - 1
        val line = lines[indexY]

        val paddedText = text.padStart(maxTextSize, '0')

        val indexX = (maxTextSize + separatorSize) * x

        val newLine =
            line.replaceRange(startIndex = indexX, endIndex = indexX + paddedText.length, replacement = paddedText)

        lines.set(indexY, newLine)
    }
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
    }.sortedBy { it.firstId }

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