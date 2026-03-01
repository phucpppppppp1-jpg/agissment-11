/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP;

import java.util.Scanner;

public abstract class Vehicle implements IVehicle {

    protected String id;
    protected String brand;
    protected String model;
    protected int rentalDays;
    protected double rentalPricePerDay;

    protected static Scanner sc = new Scanner(System.in);

    public Vehicle() {}

    public Vehicle(String id, String brand, String model,
                   int rentalDays, double rentalPricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentalDays = rentalDays;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public void addVehicle() {
        System.out.print("Enter ID: ");
        id = sc.nextLine().trim();

        System.out.print("Enter Brand: ");
        brand = sc.nextLine().trim();

        System.out.print("Enter Model: ");
        model = sc.nextLine().trim();

        System.out.print("Enter Rental Days: ");
        rentalDays = sc.nextInt();

        System.out.print("Enter Rental Price Per Day: ");
        rentalPricePerDay = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void updateVehicle() {
        System.out.print("Update Brand: ");
        brand = sc.nextLine().trim();

        System.out.print("Update Model: ");
        model = sc.nextLine().trim();

        System.out.print("Update Rental Days: ");
        rentalDays = sc.nextInt();

        System.out.print("Update Rental Price Per Day: ");
        rentalPricePerDay = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Rental Price/Day: " + rentalPricePerDay);
    }
}