package net.sheltem.aoc.y2026

import net.sheltem.common.Grid
import net.sheltem.common.PositionInt
import net.sheltem.common.toGrid
import net.sheltem.common.x
import net.sheltem.common.y

suspend fun main() = Day03().run()

class Day03 : Day<Int> (30, 50) {

    override suspend fun part1(input: List<String>): Int = input
        .toGrid<Char>()
        .countSquares()

    override suspend fun part2(input: List<String>): Int = input
        .toGrid<Char>()
        .countSquares(true)

    private fun Grid<Char>.countSquares(bend: Boolean = false): Int {
        var squares = 0
        (0..this.maxY)
            .forEach { currY ->
                (0..this.maxX)
                    .forEach { currX ->
                        if (this[currX to currY] == '#') {
                            val candidates = this.findCandidates(currX to currY, bend)
                            candidates.forEach {
                                if (this.checkSquare(currX to currY, it.x, it.y)) squares++
                            }
                        }
                    }
            }
        return squares
    }

    private fun Grid<Char>.checkSquare(pos: PositionInt, xDist: Int, yDist: Int): Boolean {
        val firstCorner = pos.x + xDist to pos.y + yDist
        val secondCorner = firstCorner.x - yDist to firstCorner.y + xDist
        val thirdCorner = secondCorner.x - xDist to secondCorner.y - yDist
        return this[firstCorner] == '#' && this[secondCorner] == '#' && this[thirdCorner] == '#'
    }

    private fun Grid<Char>.findCandidates(pos: PositionInt, bend: Boolean) =
        if (bend) {
            ((pos.y)..this.maxY)
                .flatMap { currY ->
                    ((pos.x + 1)..this.maxX)
                        .filter { this[it to currY] == '#' }
                        .map { it - pos.x to currY - pos.y }
                }
        } else {
            ((pos.x + 1)..this.maxX)
                .filter { this[it to pos.y] == '#' }
                .map { it - pos.x to 0 }
        }
}
