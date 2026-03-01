/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOP;

/**
 *
 * @author phucp
 */
import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleList list = new VehicleList();
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Truck");
            System.out.println("3. Update Vehicle by ID");
            System.out.println("4. Delete Vehicle by ID");
            System.out.println("5. Find Vehicle by ID");
            System.out.println("6. Display All Vehicles");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    Car car = new Car();
                    car.addVehicle();
                    list.addVehicle(car);
                }
                case 2 -> {
                    Truck truck = new Truck();
                    truck.addVehicle();
                    list.addVehicle(truck);
                }
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    String idUpdate = sc.nextLine();
                    if (!list.updateVehicleById(idUpdate)) {
                        System.out.println("Not found!");
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    String idDelete = sc.nextLine();
                    if (!list.deleteVehicleById(idDelete)) {
                        System.out.println("Not found!");
                    }
                }
                case 5 -> {
                    System.out.print("Enter ID to find: ");
                    String idFind = sc.nextLine();
                    list.findVehicleById(idFind);
                }
                case 6 ->
                    list.displayAllVehicles();
            }
        } while (choice != 0);
    }
}
