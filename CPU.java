/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minicomputerhardware;


public class CPU {
    private String model;
    private int cores;
    private double clockSpeedGHz;
    private int accumulator;
    private int programCounter; 
    
    public CPU()
    {
        model="";
        cores=5;
        clockSpeedGHz=1; 
        accumulator=0;
        programCounter=0;
    }
    public CPU(String model, int cores, double clockSpeedGHz) {
        this.model=model;
        if(cores>=1&&cores<=9){
        this.cores=cores;}
        if(clockSpeedGHz>0){
        this.clockSpeedGHz=clockSpeedGHz;}
resetRegisters();
    }
    public void resetRegisters() {
        this.accumulator = 0;
        this.programCounter = 0;
    }
    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeedGHz() {
        return clockSpeedGHz;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public void setProgramCounter(int programCounter) {
        if(programCounter>=0)
        this.programCounter = programCounter;
    }
    
    public void displaySpecifications()
    {
        System.out.println("the CPU model: "+model+" ,Cores: "+cores+" ,clock: "+clockSpeedGHz+"GHz"+"  ,ACC: "+accumulator+" ,PC:"+programCounter);
    }
}
