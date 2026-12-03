package day02.initial

import java.io.File

fun main() {
    // Started: 2026-12-02 17:04
    // Finished: 2026-12-02 17:14
    // Solution: 3492
//    solvePart1()

    // Started: 2026-12-03 15:27
    // Finished: 2026-12-03 15:40
    // Solution: 5749
    solvePart2()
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
    val input = File("src/jvmMain/kotlin/day02/input/input.txt")

    var program = input.readLines()[0]

    val section = "roygbv"
    var sectionIndex = 0

    var distance = 0



    while (program.isNotBlank()) {
        // Find the farthest letter
        var maxDistance = 0
        var maxLetter = 'r'

        program.forEach { programLetter ->
            var tempDistance = 0
            var tempSectionIndex = sectionIndex
            do {
                if (tempSectionIndex + 1 > section.length - 1) {
                    tempSectionIndex = 0
                } else {
                    tempSectionIndex++
                }

                tempDistance++
            } while (section[tempSectionIndex] != programLetter)

            if (tempDistance > maxDistance) {
                maxDistance = tempDistance
                maxLetter = programLetter
            }
        }

        do {
            if (sectionIndex + 1 > section.length - 1) {
                sectionIndex = 0
            } else {
                sectionIndex++
            }

            distance++
        } while (section[sectionIndex] != maxLetter)

        program = program.replaceFirst(maxLetter.toString(), "")
    }

    val result = distance

    println(result)
}
