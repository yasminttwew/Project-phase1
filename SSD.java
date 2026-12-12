 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;

/**
 *
 * @author PC
 */
public class SSD extends Storage{
    public SSD(String deviceName, int capacity) {
        super(deviceName, capacity);
    }

    @Override
    public void write(Program program) {
        if (program == null) {
            throw new IllegalArgumentException("Program cannot be null.");
        }
        if (getStoredCount() >= getCapacity()) {
            throw new IllegalStateException("SSD storage is full.");
        }
        saveProgram(program);
    }

    @Override
    public Program read(String programName) {
        return fetchProgram(programName);
    }
}
