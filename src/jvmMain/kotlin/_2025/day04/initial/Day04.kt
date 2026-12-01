package _2025.day04.initial

import _2023.day11.initial.Grid
import _2023.day11.initial.Location
import _2023.day11.initial.rotate
import _2023.day11.initial.toPrintableString
import _2025.day04.initial.Image.*
import java.io.File

fun main() {
    // Started: 2025-12-04 16:23, stopped 16:31. 
    // Finished:
    // Solution:
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}


fun Grid(lines: List<String>): Grid<Image> {
    val list = lines.flatMapIndexed { row, line ->
        line.mapIndexed { column, char ->
            Location(value = Image(char), row = row, column = column)
        }
    }
    return Grid(list)
}


sealed interface Image {
    data class Paper(val char: Char) : Image {
        override fun toString(): String = char.toString()
    }

    object Space : Image {
        override fun toString(): String = "."
    }
}

fun Image(char: Char): Image =
    when (char) {
        '@' -> Paper(char)
        '.' -> Space
        else -> error("Invalid image char: $char")
    }


fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day04/input/input_part1_test.txt")
    val lines = input.readLines()

    val grid = Grid(lines)
    println(grid.toPrintableString(false))

    grid.rotate()

    val result = "result"

    println(result)
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day04/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}
