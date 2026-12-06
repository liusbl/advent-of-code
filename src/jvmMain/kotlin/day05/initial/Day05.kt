package day05.initial

import java.io.File

fun main() {
    // Started: 2026-12-06 19:42
    // Finished:
    // Solution:
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
}

fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day05/input/input_part1_test.txt")
    val line = input.readLines()[0]

    val a = parse(line)

    val result = a

    println(result)
}

private fun parse(line: String): List<Operation> {
    return line.split(" ").map(::Operation)
}

private sealed interface Operation {
    data class Append(val number: Int) : Operation

    data class Multiply(val number: Int) : Operation

    data class Divide(val number: Int) : Operation

    data class Convert(val from: Int, val to: Int) : Operation

    object Octet : Operation

    object Backspace : Operation
}

private fun Operation(input: String): Operation {
    val cleanInput = input.drop(1).dropLast(1)
    return when {
        cleanInput.toIntOrNull() != null -> Operation.Append(cleanInput.toInt())
        input.contains("*") -> Operation.Multiply(input.filter { it.isDigit() }.toInt())
        input.contains("/") -> Operation.Divide(input.filter { it.isDigit() }.toInt())
        input.contains("->") -> {
            val (from, to) = cleanInput
                .split("->")
                .filter { it.isNotBlank() }
                .map { it.toInt() }
            Operation.Convert(from, to)
        }
        input == "[oct]" -> Operation.Octet
        input == "[bksp]" -> Operation.Backspace
        else -> error("Invalid operation input: $input")
    }
}

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day05/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}