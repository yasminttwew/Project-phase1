/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;

/**
 *
 * @author PC
 */
public class RAM {
  private double totCapacityGB;   
  private double usedMemoryGB; 

    public RAM(double totCapacityGB) {
        this.totCapacityGB = totCapacityGB;
        this.usedMemoryGB=0;
    }

    public RAM() {
        this.totCapacityGB=67;
        this.usedMemoryGB=0;
    }

    public double getTotCapacityGB() {
        return totCapacityGB;
    }

    public double getUsedMemoryGB() {
        return usedMemoryGB;
    }
    public double getAvailableMemoryGB(){
      return totCapacityGB - usedMemoryGB;  
    }
  public boolean allocate(int amountGB) {
        if (amountGB <= 0) {
            System.out.println("Invalid : amount must be positive");
            return false;
        }
        if (amountGB > getAvailableMemoryGB()) {
            System.out.println("That’s not possible, there isn’t enough free gigabyte space for this amount, " + amountGB+ " GB, the available is" + getAvailableMemoryGB() + " GB");
            return false;
        }
        usedMemoryGB += amountGB;
        return true;
    }
  public boolean release(int amountGB) {
        if (amountGB <= 0) {
            System.out.println("Invalid : amount must be positive.");
            return false;
        }
        if (amountGB > usedMemoryGB) {
            System.out.println("Invalid : cannot release " + amountGB
                    + " GB when only " + usedMemoryGB + " GB is used");
            return false;
        }
        usedMemoryGB -= amountGB;
        return true;
    }
  public void displayMemoryStatus() {
        System.out.println("  RAM Total: " + totCapacityGB + " GB" + " | Used: " + usedMemoryGB + " GB" + " | Available: " + getAvailableMemoryGB() + " GB");
  }
}
