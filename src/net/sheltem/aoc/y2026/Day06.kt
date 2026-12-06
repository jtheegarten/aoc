package net.sheltem.aoc.y2026

import net.sheltem.common.Grid

suspend fun main() = Day06().run()

class Day06 : Day<Int> (6, 193050) {

    override suspend fun part1(input: List<String>): Int = input
        .toLightsGrid()
        .findCentre()

    override suspend fun part2(input: List<String>): Int = 5

    private fun List<String>.toLightsGrid(): Map<Int, Set<Int>> {
        val lights = mutableMapOf<Int, MutableSet<Int>>()

        this.forEach {
            val id = it.split("-").first().toInt()
            val connections = it.split("-")[1].split(",").map { it.toInt() }

            connections.forEach { connection ->
                lights.getOrPut(id) { mutableSetOf() }.add(connection)
                lights.getOrPut(connection) { mutableSetOf() }.add(id)
            }
        }
        return lights
    }

    private fun Map<Int, Set<Int>>.findCentre(): Int {
        var frontiers = values.filter { it.size == 2 }

        while (true) {
            frontiers = frontiers.map { frontier ->
                frontier.flatMap { this[it]!! }.toSet()
            }

            val common = frontiers.reduceOrNull { acc, frontier ->
                acc intersect frontier
            } ?: emptySet()

            if (common.isNotEmpty()) {
                return common.first()
            }
        }
    }
}
