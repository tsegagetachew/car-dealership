package com.pluralsight;

import java.io.*;
import java.util.*;

public class DealershipFileManager {

    private final String fileName = "inventory.csv";

    public Dealership getDealership() {
        Dealership dealership = null;

        try {
            Scanner scanner = new Scanner(new File(fileName));

            String firstLine = scanner.nextLine();
            String[] dealerParts = firstLine.split("\\|");
            dealership = new Dealership(dealerParts[0], dealerParts[1], dealerParts[2]);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\\|");

                int vin          = Integer.parseInt(parts[0]);
                int year         = Integer.parseInt(parts[1]);
                String make      = parts[2];
                String model     = parts[3];
                String type      = parts[4];
                String color     = parts[5];
                int odometer     = Integer.parseInt(parts[6]);
                double price     = Double.parseDouble(parts[7]);

                dealership.addVehicle(new Vehicle(vin, year, make, model, type, color, odometer, price));
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return dealership;
    }

    public void saveDealership(Dealership dealership) {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(fileName));

            writer.println(dealership.getName() + "|" +
                    dealership.getAddress() + "|" +
                    dealership.getPhone());

            for (Vehicle v : dealership.getAllVehicles()) {
                writer.println(v.getVin()         + "|" +
                        v.getYear()        + "|" +
                        v.getMake()        + "|" +
                        v.getModel()       + "|" +
                        v.getVehicleType() + "|" +
                        v.getColor()       + "|" +
                        v.getOdometer()    + "|" +
                        v.getPrice());
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}


