package day04.initial

import java.io.File

fun main() {
    // Started: 2026-12-04 15:18
    // Finished: 2026-12-05 15:49
    // Solution: 7968
//    solvePart1()

    // Started: 2026-12-04 16:07
    // Paused: 2026-12-04 16:18
    // Started: 2026-12-04 17:00
    // Paused: 2026-12-04 17:25
    // Started: 2026-12-04 21:05
    // Paused: 2026-12-04 21:23
    // Finished:
    // Solution:
    solvePart2()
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

private fun doThing(barcode: String): String {
    var sequence = ""
    val colors = "roygbv"

    var index = 0;
    val segmentList = barcode.toMutableList()

    while (index < segmentList.size - 1) {
        val segment = segmentList[index]
        if (segment != '?') {
            sequence += segment
            println("State: Color $segment. Index: $index. Checking sequence: $sequence")
            println("${barcode.toMutableList().apply { this[index] = this[index].toString().capitalize()[0] }}")
            val valid = isSequenceValid(barcode, sequence)
            if (valid) {
                return sequence
            }
        } else {
            println("-----")
            println("State: Question mark. Index: $index. Iterate colors.")
            println("${barcode.toMutableList().apply { this[index] = this[index].toString().capitalize()[0] }}")
            colors.forEach { color ->
                val tempSequence = sequence + color
                println("State: Iterating through colors. Index: $index, Checking sequence: $tempSequence")
                val valid = isSequenceValid(barcode, tempSequence)
                if (valid) {
                    return tempSequence
                }
            }
        }

        index++
    }

    error("NO FOUND")
}

fun isSequenceValid(barcode: String, sequence: String): Boolean {
    val invalid = barcode.withIndex().any { (index, segment) ->
        if (segment == '?') return false

        val sequenceColor = sequence[index % sequence.length]

        if (sequenceColor == segment) {
            return false
        } else {
            return true
        }
    }

    return !invalid
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day04/input/input_part2_test.txt")
//    val barcode = input.readLines().joinToString(separator = "") { it.trim() }
    val barcode = "o??v???y"

    val result = "result"

    println(dfs("", barcode))
}

fun dfs(sequence: String, barcode: String): String? {
    println("Testing sequence: $sequence")
    val colors = "roygbv"

    if (sequence.length > barcode.length) return null

    // First - test sequence.

    val valid = barcode.withIndex().all { (index, segment) ->
        if (segment == '?') {
            true
        } else {
            sequence.isNotBlank() && sequence[index % sequence.length] == segment
        }
    }

    if (valid) {
        return sequence
    }

    barcode.forEachIndexed { index, segment ->
        println("Index: $index")
        if (segment != '?') {
            println("Sequence update: $sequence")
            return dfs(sequence + segment, barcode)
        } else {
            colors.forEach { color ->
                return dfs(sequence + color, barcode.replaceFirst('?', color))
            }
        }
    }

    error("NONON")
}
