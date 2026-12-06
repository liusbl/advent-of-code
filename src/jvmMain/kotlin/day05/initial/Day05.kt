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

    val operationList = parse(line)

    println(operationList)
}

private fun parse(line: String): List<Operation> {
    return line.split(" ").map(::Operation)
}

private sealed interface Operation {
    fun modify(input: Int): Int

    data class Append(val number: Int) : Operation {
        override fun modify(input: Int) = "$input$number".toInt()
    }

    data class Multiply(val number: Int) : Operation {
        override fun modify(input: Int) = input * number
    }

    data class Divide(val number: Int) : Operation {
        override fun modify(input: Int) = input / number
    }

    data class Convert(val from: Int, val to: Int) : Operation {
        override fun modify(input: Int) =
            input.toString().replace(from.toString(), to.toString()).toInt()
    }

    object Octet : Operation {
        override fun modify(input: Int) = input.toString(8).toInt()
    }

    object Backspace : Operation {
        override fun modify(input: Int) = input.toString().drop(1).toIntOrNull() ?: 0
    }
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