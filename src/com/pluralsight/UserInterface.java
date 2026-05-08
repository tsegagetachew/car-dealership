package com.pluralsight;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Dealership dealership;
    private Scanner scanner = new Scanner(System.in);


    public UserInterface() {
        DealershipFileManager fileManager = new DealershipFileManager();
        dealership = fileManager.getDealership();
    }

    public void display() {

        boolean running = true;

        while (running) {

            System.out.println("\nDealership Menu");
            System.out.println("1.Find vehicles by price");
            System.out.println("2.Find vehicles by make/model");
            System.out.println("3.Find vehicles by year");
            System.out.println("4.Find vehicles by color");
            System.out.println("5.Find vehicles by mileage");
            System.out.println("6.Find vehicles by type");
            System.out.println("7.List ALL vehicles");
            System.out.println("8.Add vehicle");
            System.out.println("9.Remove vehicle");
            System.out.println("99.Quit");

            System.out.print("Enter command: ");

            int command = scanner.nextInt();

            switch (command) {

                case 1:
                    processGetByPriceRequest();
                    break;

                case 2:
                    processGetByMakeModelRequest();
                    break;

                case 3:
                    processGetByYearRequest();
                    break;

                case 4:
                    processGetByColorRequest();
                    break;

                case 5:
                    processGetByMileageRequest();
                    break;

                case 6:
                    processGetByVehicleTypeRequest();
                    break;

                case 7:
                    processGetAllVehiclesRequest();
                    break;

                case 8:
                    processAddVehicleRequest();
                    break;

                case 9:
                    processRemoveVehicleRequest();
                    break;

                case 99:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid command.");
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByPriceRequest() {
        System.out.print("Enter minimum price: ");
        double min = scanner.nextDouble();
        System.out.print("Enter maximum price: ");
        double max = scanner.nextDouble();
        scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByPrice(min, max);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByMakeModelRequest() {
        System.out.print("Enter make: ");
        String make = scanner.nextLine();
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByMakeModel(make, model);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByYearRequest() {
        System.out.print("Enter minimum year: ");
        int min = scanner.nextInt();
        System.out.print("Enter maximum year: ");
        int max = scanner.nextInt();
        scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByYear(min, max);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByColorRequest() {
        System.out.print("Enter color: ");
        String color = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByColor(color);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByMileageRequest() {
        System.out.print("Enter minimum mileage: ");
        int min = scanner.nextInt();
        System.out.print("Enter maximum mileage: ");
        int max = scanner.nextInt();
        scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByMileage(min, max);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetByVehicleTypeRequest() {
        System.out.print("Enter vehicle type (car, truck, SUV, van): ");
        String type = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByType(type);
        if (results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press Enter to continue..");

        scanner.nextLine();
    }

    public void processGetAllVehiclesRequest() {
        for (Vehicle vehicle : dealership.getAllVehicles()) {
            System.out.println(vehicle.getDetails());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Press 

