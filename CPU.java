/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;
import java.util.ArrayList;

public class CPU {
     private int accumulator;
    private int programCounter;

    public CPU() {
        reset();
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void reset() {
        this.accumulator = 0;
        this.programCounter = 0;
    }

    public void runProgram(Program program, RAM ram) throws InvalidInstructionException {
        if (program == null) {
            throw new IllegalArgumentException("Program cannot be null.");
        }
        reset();
        ArrayList<Instruction> instructions = program.getInstructions();

        while (programCounter < instructions.size()) {
            Instruction inst = instructions.get(programCounter);
            String opcode = inst.getOpcode();
            int operand = inst.getOperand();

            switch (opcode) {
                case "LOAD":
                    accumulator = operand;
                    programCounter++;
                    break;
                case "ADD":
                    accumulator += operand;
                    programCounter++;
                    break;
                case "SUB":
                    accumulator -= operand;
                    programCounter++;
                    break;
                case "DIV":
                    if (operand == 0) {
                        throw new ArithmeticException("Division by zero.");
                    }
                    accumulator /= operand;
                    programCounter++;
                    break;
                case "STORE":
                    if (ram != null) {
                        ram.writeValue(operand, accumulator);
                    }
                    programCounter++;
                    break;
                case "PRINT":
                    System.out.println("Output: " + accumulator);
                    programCounter++;
                    break;
                case "HALT":
                    return;
                default:
                    throw new InvalidInstructionException("Unsupported instruction: " + opcode);
            }
        }
    }
}
