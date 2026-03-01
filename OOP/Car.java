/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP;

public class Car extends Vehicle {

    private int numberOfSeats;
    private String fuelType;

    public Car() {}

    @Override
    public void addVehicle() {
        super.addVehicle();

        System.out.print("Enter Number Of Seats: ");
        numberOfSeats = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Fuel Type (petrol/diesel/electric): ");
        fuelType = sc.nextLine().trim();
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();

        System.out.print("Update Number Of Seats: ");
        numberOfSeats = sc.nextInt();
        sc.nextLine();

        System.out.print("Update Fuel Type: ");
        fuelType = sc.nextLine().trim();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number Of Seats: " + numberOfSeats);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("--------------------------");
    }
}