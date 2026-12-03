package net.sheltem.aoc.y2026

import net.sheltem.common.Grid
import net.sheltem.common.PositionInt
import net.sheltem.common.toGrid
import net.sheltem.common.x
import net.sheltem.common.y

suspend fun main() = Day03().run()

class Day03 : Day<Int> (30, 23) {

    override suspend fun part1(input: List<String>): Int = input
        .toGrid<Char>()
        .countSquares()

    override suspend fun part2(input: List<String>): Int = 23

    private fun Grid<Char>.countSquares(): Int {
        var squares = 0
        (0..this.maxY)
            .forEach { currY ->
                (0..this.maxX)
                    .forEach { currX ->
                        if (this.get(currX to currY) == '#') {
                            val candidates = this.findCandidates(currX to currY)
                            candidates.forEach {
                                if (this.checkSquare(currX to currY, it - currX)) squares++
                            }
                        }
                    }
            }
        return squares
    }

    private fun Grid<Char>.checkSquare(pos: PositionInt, size: Int) =
        this[pos.x + size to pos.y] == '#' && this[pos.x to pos.y + size] == '#' && this[pos.x + size to pos.y + size] == '#'

    private fun Grid<Char>.findCandidates(pos: PositionInt) =
        ((pos.x + 1)..this.maxX)
            .filter { this[it to pos.y] == '#' }
}
