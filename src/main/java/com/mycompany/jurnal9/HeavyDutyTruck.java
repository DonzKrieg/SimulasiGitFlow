/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jurnal9;

/**
 *
 * @author Donnn
 */
public class HeavyDutyTruck extends Vehicle {
    private double fuelConsumption; 
    private double distance; 
    private double maintenanceCost; 

    public HeavyDutyTruck(String plateNumber, double capacity, double fuelConsumption, double distance, double maintenanceCost) { 
        super(plateNumber, capacity); 
        this.fuelConsumption = fuelConsumption; 
        this.distance = distance; 
        this.maintenanceCost = maintenanceCost; 
    } 

    @Override 
    public double calculateOperationalCost() { 
        return (fuelConsumption * distance * 1.5) + maintenanceCost; // 1.5 sebagai biaya bahan bakar per liter, ditambah biaya perawatan 
    } 
}
