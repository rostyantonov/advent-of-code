package aoc.year2016.entity

import aoc.common.entity.Direction
import aoc.ksp.GenerateStructure

@GenerateStructure(lineBased = true)
data class WalkerInstruction(
    val direction: Direction,
    val steps: Int,
)
