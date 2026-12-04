package net.sheltem.aoc.y2026

suspend fun main() = Day04().run()

class Day04 : Day<Int> (16, 29) {

    override suspend fun part1(input: List<String>): Int = input
        .sumOf(::solve)

    override suspend fun part2(input: List<String>): Int = input.joinToString("")
        .let(::solve)

    private fun solve(barcode: String): Int =
        (1..barcode.length).firstOrNull { patternSize ->
            barcode.withIndex()
                .filter { it.value != '?' }
                .groupBy({ it.index % patternSize }, { it.value })
                .values
                .all { it.distinct().size == 1 }
        } ?: 0

}
