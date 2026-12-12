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
public abstract class Storage {
 private String deviceName;
    private int capacity;
    private ArrayList<Program> storedPrograms;

    public Storage(String deviceName, int capacity) {
        this.deviceName = deviceName;
        this.capacity = capacity;
        this.storedPrograms = new ArrayList<>();
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getCapacity() {
        return capacity;
    }

    protected void saveProgram(Program program) {
        storedPrograms.add(program);
    }

    protected Program fetchProgram(String programName) {
        for (Program program : storedPrograms) {
            if (program.getName().equals(programName)) {
                return program;
            }
        }
        return null;
    }

    protected int getStoredCount() {
        return storedPrograms.size();
    }

    public abstract void write(Program program);

    public abstract Program read(String programName);
}
