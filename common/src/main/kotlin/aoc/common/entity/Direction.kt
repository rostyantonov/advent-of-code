package aoc.common.entity

import aoc.ksp.StructureName

enum class Direction {
    @StructureName("U")
    UP,

    @StructureName("L")
    LEFT,

    @StructureName("D")
    DOWN,

    @StructureName("R")
    RIGHT,
}
