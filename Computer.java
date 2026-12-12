/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;

/**
 *
 * @author PC
 */
public class Computer {
    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isOn;

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Computer model cannot be empty.");
        }
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("CPU, RAM, and Storage cannot be null.");
        }
        this.model = model.trim();
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.isOn = false;
    }

    public String getModel() {
        return model;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isOn() {
        return isOn;
    }

    public void powerOn() {
        this.isOn = true;
    }

    public void shutDown() {
        this.isOn = false;
        this.cpu.reset();
    }

   
    public void saveProgramToStorage(Program program) {
        storage.write(program);
    }

    public void executeProgram(String programName) throws InvalidInstructionException {
        if (!isOn) {
            throw new IllegalStateException("Computer is OFF.");
        }
        Program program = storage.read(programName);
        if (program == null) {
            throw new IllegalArgumentException("Program not found in storage: " + programName);
        }
        boolean loaded = ram.loadProgram(program);
        if (!loaded) {
            throw new IllegalStateException("Insufficient RAM instructions space.");
        }
        try {
            cpu.runProgram(program, ram);
        } finally {
            ram.unloadProgram(program.getName());
        }
    }

    public void displaySpecifications() {
        System.out.println("Model: " + model);
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Storage: " + storage.getDeviceName() + " (Capacity: " + storage.getCapacity() + ")");
        System.out.println("RAM Instructions: " + ram.getUsedInstructions() + "/" + ram.getMaxInstructions());
    }
}
