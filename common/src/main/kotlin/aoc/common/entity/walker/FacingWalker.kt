package aoc.common.entity.walker

import aoc.common.entity.Direction
import aoc.common.entity.Direction.DOWN
import aoc.common.entity.Direction.LEFT
import aoc.common.entity.Direction.RIGHT
import aoc.common.entity.Direction.UP
import aoc.common.entity.Position

class FacingWalker(
    override var position: Position = Position(0, 0),
    var facingDirection: Direction = UP,
) : Walker() {
    fun moveForward(steps: Int = 1) {
        when (facingDirection) {
            UP -> repeat(steps) { moveUp() }
            LEFT -> repeat(steps) { moveLeft() }
            RIGHT -> repeat(steps) { moveRight() }
            DOWN -> repeat(steps) { moveDown() }
        }
    }

    fun turnRight() {
        facingDirection =
            when (facingDirection) {
                UP -> RIGHT
                RIGHT -> DOWN
                DOWN -> LEFT
                LEFT -> UP
            }
    }

    fun turnLeft() {
        facingDirection =
            when (facingDirection) {
                UP -> LEFT
                LEFT -> DOWN
                DOWN -> RIGHT
                RIGHT -> UP
            }
    }
}
