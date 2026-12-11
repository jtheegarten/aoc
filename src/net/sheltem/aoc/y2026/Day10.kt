package net.sheltem.aoc.y2026

import net.sheltem.common.Grid
import net.sheltem.common.toGrid

suspend fun main() = Day10().run()

class Day10 : Day<Long>(48384, 193050) {

    override suspend fun part1(input: List<String>): Long = input
        .toGrids()
        .map { it.solve() }
        .map { it.toLong() }
        .reduce { acc, i -> acc * i }

    override suspend fun part2(input: List<String>): Long = 5

    private fun Grid<Char>.solve(): Int =
        filter { it.second == '@' }
            .mapNotNull {
                this.bfs(
                    it.first,
                    'S'
                ) { pos -> this[pos] == '#' }
            }.sumOf { it.size - 1 }

    private fun List<String>.toGrids(): List<Grid<Char>> {
        val grids = mutableListOf<List<String>>()
        var current = mutableListOf<String>()

        for (line in this) {
            if (line.isEmpty()) {
                if (current.isNotEmpty()) {
                    grids.add(current)
                    current = mutableListOf()
                }
            } else {
                current.add(line)
            }
        }
        if (current.isNotEmpty()) grids.add(current)
        return grids.map { it.toGrid() }
    }
}
