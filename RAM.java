/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;
import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author PC
 */
public class RAM {
   private int maxInstructions;
    private int usedInstructions;
    private ArrayList<Program> loadedPrograms;
    private HashMap<Integer, Integer> memoryData;

    public RAM(int maxInstructions) {
        if (maxInstructions <= 0) {
            throw new IllegalArgumentException("RAM capacity must be greater than zero.");
        }
        this.maxInstructions = maxInstructions;
        this.usedInstructions = 0;
        this.loadedPrograms = new ArrayList<>();
    }

    public int getMaxInstructions() {
        return maxInstructions;
    }

    public int getUsedInstructions() {
        return usedInstructions;
    }

    public int getAvailableInstructions() {
        return maxInstructions - usedInstructions;
    }

    public ArrayList<Program> getLoadedPrograms() {
        return new ArrayList<>(loadedPrograms);
    }

    public boolean loadProgram(Program program) {
        if (program == null) {
            return false;
        }
        int required = program.getSize();
        if (required > getAvailableInstructions()) {
            return false;
        }
        loadedPrograms.add(program);
        usedInstructions += required;
        return true;
    }

    public boolean unloadProgram(String programName) {
        for (int i = 0; i < loadedPrograms.size(); i++) {
            Program p = loadedPrograms.get(i);
            if (p.getName().equals(programName)) {
                usedInstructions -= p.getSize();
                loadedPrograms.remove(i);
                return true;
            }
        }
        return false;
    }
    public void writeValue(int address, int value) {
    if (address < 0) {
        throw new IllegalArgumentException("Invalid memory address.");
    }
    memoryData.put(address, value);
}

public int readValue(int address) {
    return memoryData.getOrDefault(address, 0);}
}
