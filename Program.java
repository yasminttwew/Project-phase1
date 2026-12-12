/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;
 import java.util.ArrayList;

/**
 *
 * @author PC
 */
public class Program {
   


    private String name;
    private ArrayList<Instruction> instructions = new ArrayList<>();

    public Program(String name) { 
        this.name = name; }

    public void addInstruction(Instruction instruction) {
        if (instruction == null)
            throw new IllegalArgumentException("Instruction cannot be null");
        instructions.add(instruction);
    }

    public Instruction getInstruction(int index) { return instructions.get(index); }

   
    public int getSize() { return instructions.size(); }

    public String getName() { return name; }
public ArrayList<Instruction> getInstructions() {
    return new ArrayList<>(instructions);
}

    @Override
    public String toString() { return name + " (" + getSize() + " instructions)"; }

}
