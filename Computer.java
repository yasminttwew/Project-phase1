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
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer() {
        name="";
        poweredOn=false;
    }

    public Computer(String name, CPU cpu, RAM ram, Storage storage, boolean poweredOn) {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = poweredOn;
    }

    public String getName() {
        return name;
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
    public boolean ispowerOn() {
        if (poweredOn) {
            System.out.println(name + " is already ON");
            return false;
        }
        poweredOn = true;
        cpu.resetRegisters();
        System.out.println(name + " powered ON");
        return true;
    }
    public boolean isshutDown() {
        if (!poweredOn) {
            System.out.println(name + " is already OFF");
            return false;
        }
        poweredOn = false;
        System.out.println(name + " shut down");
        return true;
    }
    public void displayPowerStatus() {
        System.out.println("Computer [(" + name + ") Power Status: " + (poweredOn ? "ON" : "OFF"));
    }
    public void displaySpecifications() {
        System.out.println("--- System Specifications: " + name + " ---");
        displayPowerStatus();
        cpu.displaySpecifications();
        ram.displayMemoryStatus();
        storage.displaySpecifications();
      System.out.println("-----------------------------------------");
}
}