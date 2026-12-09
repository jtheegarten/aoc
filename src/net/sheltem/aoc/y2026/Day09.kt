package net.sheltem.aoc.y2026

import net.sheltem.common.Direction
import net.sheltem.common.Direction.EAST
import net.sheltem.common.Direction.NORTH
import net.sheltem.common.Direction.SOUTH
import net.sheltem.common.Direction.WEST
import net.sheltem.common.Grid
import net.sheltem.common.move
import net.sheltem.common.toGrid
import net.sheltem.common.x
import net.sheltem.common.y

suspend fun main() = Day09().run()

class Day09 : Day<Long>(1853455L, 193050L) {

    override suspend fun part1(input: List<String>): Long = input
        .toGrid<Char>()
        .solve()
        .calc()

    override suspend fun part2(input: List<String>): Long = 5L

    private fun Grid<Char>.calc(): Long =
        this.transform { pos, ch ->
            ch.value() * (1 + (pos.x * 1000) + pos.y).toLong()
        }.allFields.sum()

    private fun Char.value(): Long =
        when (this) {
            '|' -> 2
            '-' -> 3
            'F' -> 5
            '7' -> 7
            'L' -> 11
            'J' -> 13
            else -> 0
        }.toLong()

    private fun Grid<Char>.solve(): Grid<Char> {
        var changed = true
        while (changed) {
            changed = false
            val candidates = this.filter { it.second == '.' }
            candidates.forEach { (pos, _) ->
                when {
                    ((this[pos.move(EAST)].isConnection(EAST) && this[pos.move(SOUTH)].isConnection(SOUTH)) ||
                            (this[pos.move(WEST)].isBlocked(WEST) && this[pos.move(NORTH)].isBlocked(NORTH) && this[pos.move(SOUTH)].isOpen(SOUTH) && this[pos.move(EAST)].isOpen(EAST))) -> {
                        changed = true
                        this[pos] = 'F'
                    }

                    ((this[pos.move(WEST)].isConnection(WEST) && this[pos.move(SOUTH)].isConnection(SOUTH)) ||
                            (this[pos.move(EAST)].isBlocked(EAST) && this[pos.move(NORTH)].isBlocked(NORTH) && this[pos.move(SOUTH)].isOpen(SOUTH) && this[pos.move(WEST)].isOpen(WEST))) -> {
                        changed = true
                        this[pos] = '7'
                    }

                    ((this[pos.move(NORTH)].isConnection(NORTH) && this[pos.move(EAST)].isConnection(EAST)) ||
                            (this[pos.move(WEST)].isBlocked(WEST) && this[pos.move(SOUTH)].isBlocked(SOUTH) && this[pos.move(NORTH)].isOpen(NORTH) && this[pos.move(EAST)].isOpen(EAST))) -> {
                        changed = true
                        this[pos] = 'L'
                    }

                    ((this[pos.move(NORTH)].isConnection(NORTH) && this[pos.move(WEST)].isConnection(WEST)) ||
                            (this[pos.move(EAST)].isBlocked(EAST) && this[pos.move(SOUTH)].isBlocked(SOUTH) && this[pos.move(NORTH)].isOpen(NORTH) && this[pos.move(WEST)].isOpen(WEST))) -> {
                        changed = true
                        this[pos] = 'J'
                    }

                    ((this[pos.move(NORTH)].isConnection(NORTH) && this[pos.move(SOUTH)].isConnection(SOUTH)) ||
                            (this[pos.move(EAST)].isBlocked(EAST) && this[pos.move(WEST)].isBlocked(WEST) && this[pos.move(NORTH)].isOpen(NORTH) && this[pos.move(SOUTH)].isOpen(SOUTH))) -> {
                        changed = true
                        this[pos] = '|'
                    }

                    ((this[pos.move(WEST)].isConnection(WEST) && this[pos.move(EAST)].isConnection(EAST)) ||
                            (this[pos.move(NORTH)].isBlocked(NORTH) && this[pos.move(SOUTH)].isBlocked(SOUTH) && this[pos.move(WEST)].isOpen(WEST) && this[pos.move(EAST)].isOpen(EAST))) -> {
                        changed = true
                        this[pos] = '-'
                    }
                }
            }
        }

        return this
    }

    private fun Char?.isBlocked(dir: Direction) =
        when (dir) {
            WEST -> this == null || this == '#' || this == '7' || this == '|' || this == 'J'
            EAST -> this == null || this == '#' || this == '|' || this == 'L' || this == 'F'
            NORTH -> this == null || this == '#' || this == 'J' || this == '-' || this == 'L'
            SOUTH -> this == null || this == '#' || this == 'F' || this == '-' || this == '7'
            else -> true
        }

    private fun Char?.isConnection(dir: Direction, withEmpty: Boolean = false) =
        when (dir) {
            WEST -> "LF-".any { it == this }
            EAST -> "J7-".any { it == this }
            NORTH -> "F7|".any { it == this }
            SOUTH -> "JL|".any { it == this }
            else -> true
        }.let {
            it || withEmpty && this == '.'
        }

    private fun Char?.isOpen(dir: Direction) = this.isConnection(dir, true)
}

