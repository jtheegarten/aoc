package net.sheltem.aoc.y2026

suspend fun main() = Day08().run()

class Day08 : Day<String>("dceacbed", "edebcaac") {

    override suspend fun part1(input: List<String>): String = findPassword(input[0], input[1].toLong() - 1, input[2].toLong())

    override suspend fun part2(input: List<String>): String = findPassword(input[0], input[1].toLong() - 1, input[2].toLong())

    private fun findPassword(seed: String, pwIndex: Long, pwLength: Long): String =
        sequence {
            var index = 0
            var state = seed

            while (true) {
                yield(state)
                state += (state.substring(index, index + index + 1).reversed())
                index++
            }
        }.first { it.length > pwIndex + pwLength }.substring(pwIndex.toInt(), pwIndex.toInt() + pwLength.toInt())
}

