package day04.initial

import java.io.File

fun main() {
    // Started: 2026-12-04 15:18
    // Finished: 2026-12-05 15:49
    // Solution: 7968
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day04/input/input.txt")
    val lines = input.readLines().map { it.trim() }

    val result = lines.withIndex().sumOf { (index, line) ->
        val options = getBarcodeOptions(listOf(), line)
        val res = options.map { option ->
            option to shortestSequenceNoHidden(option)
        }.sortedBy { it.second.length }[0].second

        res.length.also {
            println("Checking index: $index, line: $line, shortest sequence: $res")
        }
    }

    println(result)
}

//    println(shortestSequenceNoHidden("rgbrgbrgbr"))
//
//    println(getBarcodeOptions(listOf(), "o??v???y"))


private fun getBarcodeOptions(list: List<String>, barcode: String): List<String> {
    val colors = "roygbv"

    return if (barcode.contains('?')) {
        colors.flatMap { color ->
            getBarcodeOptions(list, barcode.replaceFirst('?', color))
        }
    } else {
        list + listOf(barcode)
    }
}

private fun shortestSequenceNoHidden(barcode: String): String {
    var sequence = ""
    barcode.forEach { segment ->
        sequence += segment
        if (sequence.repeat(10).startsWith(barcode)) {
            return sequence
        }
    }
    error("No shortest sequence found for $barcode")
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day04/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}
