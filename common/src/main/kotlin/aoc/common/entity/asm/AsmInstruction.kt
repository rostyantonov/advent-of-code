package aoc.common.entity.asm

import aoc.ksp.GenerateStructure
import aoc.ksp.StructureName

/**
 * Union of every opcode used by the assembunny (2015/2016) and Duet (2017) machines.
 *
 * An instruction only describes what it does to the [AsmComputer] it runs on and returns the
 * program counter delta. Opcodes with side effects outside the register file - `snd`, `rcv`, `out`,
 * `tgl` - delegate to the matching hook so that each puzzle can give them its own meaning without
 * touching the instruction set.
 */
@GenerateStructure(multiStructure = true, discriminatorField = "cmd")
sealed interface AsmInstruction {
    /**
     * Runs this instruction against [computer] and returns how far the program counter should move.
     * A delta of 0 means the instruction could not run and should be retried.
     */
    fun execute(computer: AsmComputer): Int

    @StructureName("inc")
    data class Increment(
        val register: String,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int {
            computer[register] = computer[register] + 1L
            return AsmComputer.NEXT
        }
    }

    @StructureName("hlf")
    data class Halve(
        val register: String,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int {
            computer[register] = computer[register] / 2L
            return AsmComputer.NEXT
        }
    }

    @StructureName("tpl")
    data class Triple(
        val register: String,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int {
            computer[register] = computer[register] * 3L
            return AsmComputer.NEXT
        }
    }

    @StructureName("jmp")
    data class Jump(
        val offset: Int,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int = offset
    }

    @StructureName("jie")
    data class JumpIfEven(
        val register: String,
        val offset: Int,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int =
            if (computer[register] % 2L == 0L) {
                offset
            } else {
                AsmComputer.NEXT
            }
    }

    @StructureName("jio")
    data class JumpIfOne(
        val register: String,
        val offset: Int,
    ) : AsmInstruction {
        override fun execute(computer: AsmComputer): Int =
            if (computer[register] == 1L) {
                offset
            } else {
                AsmComputer.NEXT
            }
    }
}
