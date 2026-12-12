/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;

/**
 *
 * @author PC
 */
public class Instruction {
    
    private String opcode;   
    private int operand;    

    public Instruction(String opcode, int operand) {
        if(opcode!=null)
            this.opcode=opcode;
        this.operand = operand;
    }

    public Instruction(String opcode) {
        this(opcode, 0);
    }

    public String getOpcode() { return opcode; }
    public int getOperand()   { return operand; }

    public void setOpcode(String opcode) {
        if (opcode == null || opcode.isBlank())
            throw new IllegalArgumentException("Opcode cannot be empty");
        this.opcode = opcode.toUpperCase();
    }

    public void setOperand(int operand) { this.operand = operand; }

    @Override
    public String toString() {
    if (opcode.equals("PRINT") || opcode.equals("HALT")) {
        return opcode;
    } else {
        return opcode + " " + operand;
    }
}
}

