package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Dealership {

    private String name;
    private String address;
    private String phone;

    private ArrayList<Vehicle> inventory;

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;

        inventory = new ArrayList<>();
    }

     // Getters

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }

    //setters
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }

    // Returns ALL vehicles in inventory as a list
    public ArrayList<Vehicle> getAllVehicles() {
        return inventory; // Just hand back the whole list
    }


    // Adds one vehicle to the inventory list
    public void addVehicle(Vehicle vehicle) {
        inventory.add(vehicle); // Appends the vehicle to the end of the list
    }

    // Removes one vehicle from the inventory list
    public void removeVehicle(Vehicle vehicle) {
        inventory.remove(vehicle); // Finds and removes that exact vehicle object
    }

    // Returns vehicles whose price falls between min and max
    public List<Vehicle> getVehiclesByPrice(double min, double max) {
        List<Vehicle> results = new ArrayList<>(); // Empty list to collect matches
        for (Vehicle v : inventory) {             // Loop through every vehicle
            if (v.getPrice() >= min && v.getPrice() <= max) { // Check price range
                results.add(v); // Add it if it fits
            }
        }
        return results;
    }

    // Returns vehicles that match a given make AND model
    public List<Vehicle> getVehiclesByMakeModel(String make, String model) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : inventory) {
            if (v.getMake().equalsIgnoreCase(make) && v.getModel().equalsIgnoreCase(model)) {
                results.add(v);
            }
        }
        return results;
    }

    // Returns vehicles whose year falls between min and max
    public List<Vehicle> getVehiclesByYear(int min, int max) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : inventory) {
            if (v.getYear() >= min && v.getYear() <= max) {
                results.add(v);
            }
        }
        return results;
    }

    // Returns vehicles that match a given color
    public List<Vehicle> getVehiclesByColor(String color) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : inventory) {
            if (v.getColor().equalsIgnoreCase(color)) {
                results.add(v);
            }
        }
        return results;
    }

    // Returns vehicles whose mileage falls between min and max
    public List<Vehicle> getVehiclesByMileage(int min, int max) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : inventory) {
            if (v.getOdometer() >= min && v.getOdometer() <= max) {
                results.add(v);
            }
        }
        return results;
    }

    // Returns vehicles that match a given type (car, truck, SUV, van)
    public List<Vehicle> getVehiclesByType(String vehicleType) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : inventory) {
            if (v.getVehicleType().equalsIgnoreCase(vehicleType)) {
                results.add(v);
            }
        }
        return results;
    }



}









