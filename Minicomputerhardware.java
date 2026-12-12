/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Minicomputerhardware;
import java.util.Scanner;
 import java.util.ArrayList;
/**
 *
 * @author PC
 */
public class Minicomputerhardware {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CPU cpu = new CPU();
        RAM ram = new RAM(20);
        Storage storage = new SSD("Samsung EVO", 10);
        Computer computer = new Computer("MiniPC-2026", cpu, ram, storage);

        boolean running = true;

        while (running) {
            System.out.println("\n=== MiniComputer Menu ===");
            System.out.println("1. Power ON");
            System.out.println("2. Shut Down");
            System.out.println("3. Display Specifications");
            System.out.println("4. Create & Save Program to Storage");
            System.out.println("5. Run Program from Storage");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        computer.powerOn();
                        System.out.println("Computer is now ON.");
                        break;

                    case 2:
                        computer.shutDown();
                        System.out.println("Computer is now OFF.");
                        break;

                    case 3:
                        computer.displaySpecifications();
                        break;

                    case 4:
                        System.out.print("Enter program name: ");
                        String progName = scanner.nextLine();
                        Program program = new Program(progName);

                        System.out.print("How many instructions? ");
                        int count = scanner.nextInt();
                        scanner.nextLine();

                        for (int i = 0; i < count; i++) {
                            System.out.print("Instruction " + (i + 1) + " opcode (LOAD, ADD, SUB, DIV, STORE, PRINT, HALT): ");
                            String opcode = scanner.nextLine();
                            int operand = 0;
                            if (!opcode.equalsIgnoreCase("PRINT") && !opcode.equalsIgnoreCase("HALT")) {
                                System.out.print("Operand: ");
                                operand = scanner.nextInt();
                                scanner.nextLine();
                            }
                            program.addInstruction(new Instruction(opcode, operand));
                        }

                        computer.saveProgramToStorage(program);
                        System.out.println("Program saved to storage.");
                        break;

                    case 5:
                        System.out.print("Enter program name to run: ");
                        String runName = scanner.nextLine();
                        computer.executeProgram(runName);
                        System.out.println("Execution finished. Final ACC: " + computer.getCpu().getAccumulator());
                        break;

                    case 6:
                        running = false;
                        System.out.println("Exiting simulator...");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } 
    }
    
}
