package day03.initial

import java.io.File
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
    // Started: 2026-12-03 15:43
    // Finished: 2026-12-03 16:43
    // Solution: 390
//    solvePart1()

    // Started: 2026-12-03 17:19
    // Stopped: 2026-12-03 17:58
    // Finished:
    // Solution:
    solvePart2()
}

/**
 * Examples of square coordinates:
 * 0,0 0,5 5,0, 5,5
 * 0,0 0,3 3,0, 3,3
 * 0,0 0,3 3,0, 3,3
 */
fun solvePart1() {
    val input = File("src/jvmMain/kotlin/day03/input/input.txt")
    val lines = input.readLines().map { it.trim() }

    /**
     * Strategy:
     * ++ Parse grid
     * ++ Locate all trees
     * Check each other tree to see if it forms a square, put it in the list
     * Filter by distinct
     */

    val treeList = lines.flatMapIndexed { rowIndex, row ->
        row.toList().withIndex().mapNotNull { (columnIndex, point) ->
            if (point == '#') {
                Tree(rowIndex, columnIndex)
            } else {
                null
            }
        }
    }

//    println(treeList.toDisplayString(lines.size))

    var result: MutableList<TreeSquare> = mutableListOf()

    treeList.forEach { tree ->
        println("---------------------")
        println("Examining tree: $tree")

        val squareList = tree.getSquareTreeList(treeList)

        if (squareList.isNullOrEmpty()) {
            println("No squares found")
        } else {
            result.addAll(squareList)
            squareList.forEachIndexed { index, square ->
                println()
                println("Square #$index:")
                println()
                println(square.toDisplayString(lines.size))
            }
        }
    }

//    result = result.toList()
//        .sorted()
//        .distinct()
//        .toMutableList()

    println(result.size)
}

private data class TreeSquare(
    val topLeft: Tree,
    val topRight: Tree,
    val bottomRight: Tree,
    val bottomLeft: Tree,
) : Comparable<TreeSquare> {
    override fun compareTo(other: TreeSquare): Int {
        return compareValuesBy(
            this,
            other,
            TreeSquare::topLeft,
            TreeSquare::topRight,
            TreeSquare::bottomRight,
            TreeSquare::bottomLeft
        )
    }
}

private fun TreeSquare.toList(): List<Tree> {
    return listOf(topLeft, topRight, bottomRight, bottomLeft)
}

private fun TreeSquare.toDisplayString(size: Int): String {
    return toList().toDisplayString(size = size)
}

private data class Tree(
    val row: Int,
    val column: Int
) : Comparable<Tree> {
    override fun compareTo(other: Tree): Int =
        compareValuesBy(this, other, Tree::row, Tree::column)
}

private fun Tree.getRotatedSquareTreeList(treeList: List<Tree>): List<TreeSquare>? {
    val tree = this

    // Assume always that we are topLeft (should be safe??)

    // First - find topRight (one that was not found before I guess)
    val topRightList = treeList.filter { candidateTree ->
        candidateTree != tree &&
                candidateTree.column > tree.column
    }

    if (topRightList.isEmpty()) return null

    var result: MutableList<TreeSquare> = mutableListOf()

    // Check if there is bottomRight tree
    for (topRight in topRightList) {
        val bottomRight = treeList.find { candidateTree ->
            if (candidateTree == topRight || candidateTree == tree) return@find false

            val length1 = {
                val x2 = candidateTree.column
                val y2 = candidateTree.row

                val x1 = topRight.column
                val y1 = topRight.row

                distance(x1, y1, x2, y2)
            }()

            val length2 = {
                val x2 = topRight.column
                val y2 = topRight.row

                val x1 = tree.column
                val y1 = tree.row

                distance(x1, y1, x2, y2)
            }()

            length1.equalsDelta(length2)
        }
        bottomRight ?: continue

        val bottomLeft = treeList.find { candidateTree ->
            if (candidateTree == topRight || candidateTree == tree) return@find false

            val length1 = candidateTree.distance(bottomRight)
            val length2 = tree.distance(candidateTree)

            length1.equalsDelta(length2)
        }

        bottomLeft ?: continue

        result.add(
            TreeSquare(
                topLeft = tree,
                topRight = topRight,
                bottomRight = bottomRight,
                bottomLeft = bottomLeft
            )
        )
    }

    result = result.filter { it.topRight > it.topLeft }.toMutableList()

    result = result.filter {
        val list = it.toList()
        list.distinct() == list
    }.toMutableList()

    return result.distinct()
}

private fun Tree.distance(other: Tree): Double {
    val x1 = this.column
    val y1 = this.row

    val x2 = other.column
    val y2 = other.row

    return distance(x1, x2, y1, y2)
}

fun distance(x1: Int, y1: Int, x2: Int, y2: Int): Double {
    return sqrt((x2 - x1).toDouble().pow(2) + (y2 - y1).toDouble().pow(2))
}

fun Double.equalsDelta(other: Double) = abs(this - other) < 0.000001

private fun Tree.getSquareTreeList(treeList: List<Tree>): List<TreeSquare>? {
    val tree = this

    // Assume always that we are topLeft (should be safe??)

    // First - find topRight (one that was not found before I guess)
    val topRightList = treeList.filter { candidateTree ->
        candidateTree != tree && candidateTree.row == tree.row
    }

    if (topRightList.isEmpty()) return null

    var result: MutableList<TreeSquare> = mutableListOf()

    // Check if there is bottomRight tree
    for (topRight in topRightList) {
        val bottomRight = treeList.find { candidateTree ->
            candidateTree.column == topRight.column &&
                    candidateTree.row - topRight.row == topRight.column - tree.column
        }
        bottomRight ?: continue

        val bottomLeft = treeList.find { candidateTree ->
            candidateTree.row == bottomRight.row &&
                    bottomRight.column - candidateTree.column == bottomRight.row - tree.row
        }

        bottomLeft ?: continue

        result.add(
            TreeSquare(
                topLeft = tree,
                topRight = topRight,
                bottomRight = bottomRight,
                bottomLeft = bottomLeft
            )
        )
    }

    result = result.filter { it.topRight > it.topLeft }.toMutableList()

    return result.distinct()
}

private fun List<Tree>.toDisplayString(size: Int): String {
    val treeList = this
//        val size = maxOf(treeList.maxBy { it.row }.row, treeList.maxBy { it.column }.row)
    return (0 until size).joinToString(separator = "") { i ->
        (0 until size).joinToString(separator = "") { j ->
            if (treeList.contains(Tree(row = i, column = j))) {
                "#"
            } else {
                "."
            }
        } + "\n"
    }
}

/**
 * Examples of square coordinates:
 * 0,0 0,5 5,0, 5,5
 * 0,0 0,3 3,0, 3,3
 * 0,0 0,3 3,0, 3,3
 */
fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day03/input/input_part2_test.txt")
    val lines = input.readLines().map { it.trim() }

    /**
     * Strategy:
     * ++ Parse grid
     * ++ Locate all trees
     * Check each other tree to see if it forms a square, put it in the list
     * Filter by distinct
     */

    val treeList = lines.flatMapIndexed { rowIndex, row ->
        row.toList().withIndex().mapNotNull { (columnIndex, point) ->
            if (point == '#') {
                Tree(rowIndex, columnIndex)
            } else {
                null
            }
        }
    }

//    println(treeList.toDisplayString(lines.size))

    var result: MutableList<TreeSquare> = mutableListOf()

    treeList.forEach { tree ->
        println("---------------------")
        println("Examining tree: $tree")

        val squareList = tree.getRotatedSquareTreeList(treeList)

        if (squareList.isNullOrEmpty()) {
            println("No squares found")
        } else {
            result.addAll(squareList)
            squareList.forEachIndexed { index, square ->
                println()
                println("Square #$index:")
                println()
                println(square.toDisplayString(lines.size))
            }
        }
    }

    result = result.toList()
        .sorted()
        .distinct()
        .toMutableList()

    result = result.distinctBy { treeSquare ->
        treeSquare.toList().sorted()
    }.toMutableList()

    // Validate against bullshit results by again checking every corner
    result = result.filter { treeSquare ->
        val treeList = treeSquare.toList()
        val distances = treeList.flatMap { item1 ->
            treeList.map { item2 ->
                item1.distance(item2)
            }
        }

        val maxDistance = distances.mostCommonElement()

        distances.all { it.equalsDelta(maxDistance) || it < maxDistance }
    }.toMutableList()


    println(result.size)
}

fun List<Double>.mostCommonElement(): Double {
    val list = this

    return list.groupBy { item -> list.count { it.equalsDelta(item) } }
        .toList()
        .sortedByDescending { (count, group) ->
            count
        }[0].second[0]
}

