/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP;

public class Truck extends Vehicle {

    private double loadCapacity;
    private double distance;

    public Truck() {}

    @Override
    public void addVehicle() {
        super.addVehicle();

        System.out.print("Enter Load Capacity (tons): ");
        loadCapacity = sc.nextDouble();

        System.out.print("Enter Distance (km): ");
        distance = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();

        System.out.print("Update Load Capacity: ");
        loadCapacity = sc.nextDouble();

        System.out.print("Update Distance: ");
        distance = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Load Capacity: " + loadCapacity);
        System.out.println("Distance: " + distance);
        System.out.println("--------------------------");
    }
}