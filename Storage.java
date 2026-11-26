/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;

/**
 *
 * @author PC
 */
public class Storage {
    private final String deviceName;
    private int totalCapacityGB;
    private int usedCapacityGB;

    public Storage() {
        deviceName="";
        totalCapacityGB=1;
        usedCapacityGB=0;
    }

    public Storage(String deviceName, int totalCapacityGB, int usedCapacityGB) {
        this.deviceName = deviceName;
        if(totalCapacityGB>0)
        this.totalCapacityGB = totalCapacityGB;
        this.usedCapacityGB = usedCapacityGB;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacityGB() {
        return totalCapacityGB;
    }

    public int getUsedCapacityGB() {
        return usedCapacityGB;
    }
    public int getAvailableCapacityGB()
    {
        return (getTotalCapacityGB()-getUsedCapacityGB());
    }
    public void displaySpecifications() {
        System.out.println("  [Storage] Device: " + deviceName + " | Total: " + totalCapacityGB + " GB" + " | Used: " + usedCapacityGB + " GB" + " | Available: " + getAvailableCapacityGB() + " GB");
    }
    public boolean removeData(int sizeGB) {
        if (sizeGB <= 0) {
            System.out.println("Invalid remove size: must be greater than 0 GB.");
            return false;
        }
        if (sizeGB > usedCapacityGB) {
            System.out.println("Invalid remove operation: cannot remove " + sizeGB + " GB when only " + usedCapacityGB + " GB is used.");
            return false;
        }
        usedCapacityGB -= sizeGB;
        return true;
    }
    public boolean storeData(int sizeGB) {
        if (sizeGB <= 0) {
            System.out.println("Invalid data size: must be greater than 0 GB.");
            return false;
        }
        if (sizeGB > getAvailableCapacityGB()) {
            System.out.println("Insufficient storage space: needed " + sizeGB+ " GB, available " + getAvailableCapacityGB() + " GB.");
            return false;
        }
        usedCapacityGB += sizeGB;
        return true;
    }
}
