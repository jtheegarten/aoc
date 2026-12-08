package net.sheltem.aoc.y2026

import net.sheltem.common.Grid
import net.sheltem.common.PositionInt
import net.sheltem.common.minus
import net.sheltem.common.plus

suspend fun main() = Day06().run(true)

class Day06 : Day<String> ("6", "193050") {

    override suspend fun part1(input: List<String>): String = input
        .toLightsGrid()
        .findCentre()
        .toString()

    override suspend fun part2(input: List<String>): String = input
        .toLightsGrid()
        .solve(2026)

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

    private fun Map<Int, Set<Int>>.solve(target: Int): String {
        val anchors = mapOf(1 to (47 to 30), 2 to (29 to 59), 3 to (56 to 35))
        val (origin, grid) = buildGrid(anchors)
        val (x, y) = grid.find(target) + origin
        return "$x,$y"
    }

    private fun Map<Int, Set<Int>>.buildGrid(anchors: Map<Int, PositionInt>): Pair<PositionInt, Grid<Int>> {
        val corners = keys.filter { getValue(it).size == 2 }
        val fromCorner = distancesFrom(corners.first())
        val cornerDistances = corners.drop(1).map { it to fromCorner.getValue(it) }.sortedBy { it.second }
        val side = cornerDistances.first().second
        val fromAdjacentCorner = distancesFrom(cornerDistances.first().first)

        fun relativePosition(id: Int): PositionInt {
            val d0 = fromCorner.getValue(id)
            val xNumerator = d0 - fromAdjacentCorner.getValue(id) + side
            val x = xNumerator / 2
            val y = d0 - x
            return x to y
        }

        val positions = keys.associateWith(::relativePosition)

        val absolutePositions = sequence {
            for (swap in listOf(false, true)) {
                for (signX in listOf(-1, 1)) {
                    for (signY in listOf(-1, 1)) {
                        fun transform(position: PositionInt): PositionInt {
                            val (x, y) = position
                            return if (swap) signX * y to signY * x else signX * x to signY * y
                        }

                        val (referenceId, referencePosition) = anchors.entries.first()
                        val reference = transform(positions.getValue(referenceId))
                        val offset = referencePosition - reference
                        fun absolutePosition(position: PositionInt): PositionInt = transform(position) + offset

                        if (anchors.all { (id, position) -> absolutePosition(positions.getValue(id)) == position }) {
                            yield(positions.mapValues { (_, position) -> absolutePosition(position) })
                        }
                    }
                }
            }
        }.first()

        val origin = absolutePositions.values.minOf { it.first } to absolutePositions.values.minOf { it.second }
        val nodesByPosition = absolutePositions.entries.associate { (id, position) -> position to id }
        val grid = Grid(List(side + 1) { y ->
            MutableList(side + 1) { x -> nodesByPosition.getValue(origin + (x to y)) }
        })
        return origin to grid
    }

    private fun Map<Int, Set<Int>>.distancesFrom(from: Int): Map<Int, Int> {
        val distances = mutableMapOf(from to 0)
        val queue = ArrayDeque<Int>()
        queue.add(from)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (neighbor in getValue(current)) {
                if (neighbor !in distances) {
                    distances[neighbor] = distances.getValue(current) + 1
                    queue.add(neighbor)
                }
            }
        }
        return distances
    }
}
