package net.sheltem.aoc.y2026

suspend fun main() = Day01().run()

class Day01 : Day<Int> (186276, 193050) {

    override suspend fun part1(input: List<String>): Int = lists(input)
        .sortedByDescending { it.size }
        .take(3)
        .map { it.first() }
        .reduce {acc, i -> acc * i }

    override suspend fun part2(input: List<String>): Int = lists(input)
        .sortedBy { it.size }
        .take(3)
        .map { it.first() }
        .reduce {acc, i -> acc * i }


    private fun lists(input: List<String>): List<List<Int>> = input
        .map { it.toInt() }
        .groupBy { it }
        .map { it.value }
}
