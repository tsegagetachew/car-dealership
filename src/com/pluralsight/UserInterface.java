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

                case 10:
                    processSellLeaseVehicleRequest();
                    break;

                case 99:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid command.");
            }
        }
    }

    public void processGetByPriceRequest() {
        System.out.print("Enter minimum price: ");
        double min = scanner.nextDouble();
        System.out.print("Enter maximum price: ");
        double max = scanner.nextDouble();
        scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByPrice((int)min, (int)max);
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processGetByMakeModelRequest() {
        System.out.print("Enter make: ");
        String make = scanner.nextLine();
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByMakeModel(make, model);
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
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
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processGetByColorRequest() {
        System.out.print("Enter color: ");
        String color = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByColor(color);
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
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
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processGetByVehicleTypeRequest() {
        System.out.print("Enter vehicle type (car, truck, SUV, van): ");
        String type = scanner.nextLine();
        List<Vehicle> results = dealership.getVehiclesByType(type);
        if (results == null || results.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle vehicle : results) {
                System.out.println(vehicle.getDetails());
            }
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processGetAllVehiclesRequest() {
        for (Vehicle vehicle : dealership.getAllVehicles()) {
            System.out.println(vehicle.getDetails());
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processAddVehicleRequest() {
        System.out.print("Enter VIN: ");
        int vin = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter make: ");
        String make = scanner.nextLine();
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        System.out.print("Enter vehicle type: ");
        String type = scanner.nextLine();
        System.out.print("Enter color: ");
        String color = scanner.nextLine();
        System.out.print("Enter odometer: ");
        int odometer = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        Vehicle vehicle = new Vehicle(vin, year, odometer, make, model, type, color, price);
        dealership.addVehicle(vehicle);
        DealershipFileManager.saveDealership(dealership);
        System.out.println("Vehicle added successfully!");
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processRemoveVehicleRequest() {
        System.out.print("Enter VIN of vehicle to remove: ");
        int vin = scanner.nextInt();
        scanner.nextLine();

        Vehicle toRemove = null;
        for (Vehicle v : dealership.getAllVehicles()) {
            if (v.getVin() == vin) {
                toRemove = v;
                break;
            }
        }

        if (toRemove != null) {
            dealership.removeVehicle(toRemove);
            DealershipFileManager.saveDealership(dealership);
            System.out.println("Vehicle removed successfully!");
        } else {
            System.out.println("No vehicle found with VIN: " + vin);
        }
        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }

    public void processSellLeaseVehicleRequest() {
        System.out.print("Enter VIN of vehicle to sell/lease: ");
        int vin = scanner.nextInt();
        scanner.nextLine();

        Vehicle selectedVehicle = null;
        for (Vehicle v : dealership.getAllVehicles()) {
            if (v.getVin() == vin) {
                selectedVehicle = v;
                break;
            }
        }

        if (selectedVehicle == null) {
            System.out.println("No vehicle found with VIN: " + vin);
            return;
        }

        System.out.print("Enter date (YYYYMMDD): ");
        String date = scanner.nextLine();

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter customer email: ");
        String customerEmail = scanner.nextLine();

        System.out.print("Sale or Lease? (S/L): ");
        String contractType = scanner.nextLine().toUpperCase();

        Contract contract;

        if (contractType.equals("S")) {
            System.out.print("Does the customer want to finance? (yes/no): ");
            String financeInput = scanner.nextLine().toLowerCase();
            boolean wantsFinance = financeInput.equals("yes");

            contract = new SalesContract(date, customerName, customerEmail, selectedVehicle, wantsFinance);

            System.out.println("\nSALE SUMMARY:");
            System.out.printf("Vehicle Price:   $%.2f%n", selectedVehicle.getPrice());
            System.out.printf("Sales Tax:       $%.2f%n", ((SalesContract)contract).getSalesTaxAmount());
            System.out.printf("Recording Fee:   $%.2f%n", ((SalesContract)contract).getRecordingFee());
            System.out.printf("Processing Fee:  $%.2f%n", ((SalesContract)contract).getProcessingFee());
            System.out.printf("TOTAL PRICE:     $%.2f%n", contract.getTotalPrice());
            if (wantsFinance) {
                System.out.printf("Monthly Payment: $%.2f%n", contract.getMonthlyPayment());
            } else {
                System.out.println("Payment: Cash");
            }

        } else if (contractType.equals("L")) {
            int currentYear = 2026;
            int vehicleAge = currentYear - selectedVehicle.getYear();

            if (vehicleAge > 3) {
                System.out.println("Cannot lease a vehicle more than 3 years old.");
                return;
            }

            contract = new LeaseContract(date, customerName, customerEmail, selectedVehicle);

            System.out.println("\nLEASE SUMMARY:");
            System.out.printf("Vehicle Price:         $%.2f%n", selectedVehicle.getPrice());
            System.out.printf("Expected Ending Value: $%.2f%n", ((LeaseContract)contract).getExpectedEndingValue());
            System.out.printf("Lease Fee:             $%.2f%n", ((LeaseContract)contract).getLeaseFee());
            System.out.printf("TOTAL LEASE COST:      $%.2f%n", contract.getTotalPrice());
            System.out.printf("Monthly Payment:       $%.2f%n", contract.getMonthlyPayment());

        } else {
            System.out.println("Invalid option. Enter S or L.");
            return;
        }

        ContractDataManager.saveContract(contract);
        System.out.println("\nContract saved!");

        dealership.removeVehicle(selectedVehicle);
        DealershipFileManager.saveDealership(dealership);
        System.out.println("Vehicle removed from inventory.");

        System.out.println("Press Enter to continue..");
        scanner.nextLine();
    }
}


