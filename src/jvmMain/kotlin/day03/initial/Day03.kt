package day03.initial

import java.io.File

fun main() {
    // Started: 2026-12-03 15:43
    // Finished: 2026-12-03 16:43
    // Solution: 390
    solvePart1()

    // Started:
    // Finished:
    // Solution:
    //solvePart2()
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

private fun TreeSquare.toDisplayString(size: Int): String {
    return listOf(topLeft, topRight, bottomRight, bottomLeft).toDisplayString(size = size)
}

private data class Tree(
    val row: Int,
    val column: Int
): Comparable<Tree> {
    override fun compareTo(other: Tree): Int =
        compareValuesBy(this, other, Tree::row, Tree::column)
}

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

fun solvePart2() {
    val input = File("src/jvmMain/kotlin/day03/input/input_part2_test.txt")
    val lines = input.readLines()

    val result = "result"

    println(result)
}
