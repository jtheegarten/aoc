package net.sheltem.aoc.y2026

import net.sheltem.aoc.y2026.Day05.Op.*
import net.sheltem.common.numericRegex

suspend fun main() = Day05().run()

class Day05 : Day<Int>(4268, 35332647) {

    override suspend fun part1(input: List<String>): Int = input[0]
        .parse()
        .findPaths(3)
        .sum()

    override suspend fun part2(input: List<String>): Int = input[0]
        .parse()
        .findNumbers()
        .sum()

    private fun List<Instruction>.findPaths(depth: Int): Set<Int> {
        val queue = ArrayDeque<List<Instruction>>()
        val results = mutableSetOf<Int>()
        this.filter { it.op == REPLACE || it.op == CONCAT }
            .forEach { queue.add(listOf(it)) }
        while (queue.isNotEmpty()) {
            val currentNode = queue.removeFirst()

            val newLists = this.map {
                currentNode + it
            }
            if (currentNode.size == depth - 1) {
                newLists.forEach { list ->
                    results.add(list.apply())
                }
            } else {
                queue.addAll(newLists)
            }

        }

        return results
    }

    private fun List<Instruction>.findNumbers(): Set<Int> {
        val queue = ArrayDeque<Int>()
        val results = mutableSetOf<Int>()
        queue.add(0)
        while (queue.isNotEmpty()) {
            val currentNode = queue.removeFirst()
            this.map {
                it.apply(currentNode)
            }.forEach {
                if (!results.contains(it)) {
                    queue.add(it)
                    results.add(it)
                }
            }
        }

        return results
    }

    private fun List<Instruction>.apply(): Int =
        this.fold(0) { number, instruction ->
            instruction.apply(number)
        }

    private fun String.parse() =
        this.split(" ")
            .map { instruction ->
                when {
                    instruction.startsWith("[*") -> Instruction(MULT, instruction.drop(2).dropLast(1).toInt())
                    instruction.startsWith("[/") -> Instruction(DIV, instruction.drop(2).dropLast(1).toInt())
                    instruction.startsWith("[b") -> Instruction(BACKSP)
                    instruction.startsWith("[o") -> Instruction(OCT)
                    instruction.contains("->") -> {
                        val nums = numericRegex.findAll(instruction)
                        Instruction(REPLACE, nums.first().value.toInt(), nums.drop(1).first().value.toInt())
                    }

                    else -> Instruction(CONCAT, instruction.drop(1).dropLast(1).toInt())
                }
            }

    private class Instruction(val op: Op, val num: Int? = null, val repl: Int? = null) {
        override fun toString(): String = "$op | $num | $repl"

        fun apply(number: Int): Int =
            when (op) {
                CONCAT -> (number.toString() + num).toInt()
                REPLACE -> number.toString().replace("$num", "$repl").toInt()
                MULT -> number * num!!
                DIV -> number / num!!
                OCT -> number.toString(8).toInt()
                BACKSP -> number.toString().dropLast(1).toIntOrNull() ?: 0
            }.let { num ->
                if (num > 9999) number else num
            }
    }

    private enum class Op {
        CONCAT,
        REPLACE,
        MULT,
        DIV,
        OCT,
        BACKSP;

    }
}
