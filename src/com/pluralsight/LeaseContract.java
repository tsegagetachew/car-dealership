package com.pluralsight;

public class LeaseContract extends Contract {

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicle) {
        super(date, customerName, customerEmail, vehicle);
    }

    public double getExpectedEndingValue() { return getVehicle().getPrice() * 0.50; }
    public double getLeaseFee() { return getVehicle().getPrice() * 0.07; }

    @Override
    public double getTotalPrice() {
        return getExpectedEndingValue() + getLeaseFee();
    }

    @Override
    public double getMonthlyPayment() {
        double totalPrice = getTotalPrice();
        double annualRate = 4.00 / 100;
        int months = 36;
        double monthlyRate = annualRate / 12;
        return totalPrice * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);
    }
}


