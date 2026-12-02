package net.sheltem.aoc.y2026

suspend fun main() = Day02().run()

class Day02 : Day<Int>(16, 25) {

    private val pattern = "roygbv"

    override suspend fun part1(input: List<String>): Int = input[0]
        .traverse()

    override suspend fun part2(input: List<String>): Int = input[0]
        .traverseSorted()

    private fun String.traverse(): Int {
        var pos = 0
        var steps = 0

        for (c in this) {
            if (c == pattern[pos]) {
                steps += 6
            } else {
                val distance = distance(pattern[pos], c)
                steps += distance
                val newPos = pos + distance
                pos = if (newPos >= pattern.length) newPos - pattern.length else newPos
            }

        }

        return steps
    }

    private fun String.traverseSorted(): Int {
        var pattern = this
        var currentChar = 'r'
        var steps = 0
        while (pattern.isNotEmpty()) {
            val repeats = pattern.count { it == currentChar }
            if (repeats > 0) {
//                println("Removing $repeats repeats of char $currentChar for ${repeats * 6} steps")
                steps += (repeats * 6)
                pattern = pattern.filter { it != currentChar }
//                println(pattern)
            } else {
                pattern.toList().distinct().map { distance(currentChar, it).toString() + "$it" }
                    .maxOf { it }
                    .let {
                        currentChar = it[1]
                        steps += it[0].digitToInt()
                        pattern = pattern.replaceFirst("$currentChar", "")
//                        println(pattern)
//                        println("$it -> $currentChar: $steps")
                    }
            }
        }
        return steps
    }

    private fun distance(c: Char, d: Char): Int =
        if (c == d) 6
        else {
            val cIndex = pattern.indexOf(c)
            (pattern + pattern).drop(cIndex + 1).indexOf(d) + 1
        }
}
