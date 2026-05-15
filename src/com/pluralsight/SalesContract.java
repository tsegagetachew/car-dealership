package com.pluralsight;

public class SalesContract extends Contract {
    private boolean financeOption;

    public SalesContract(String date, String customerName, String customerEmail, Vehicle vehicle, boolean financeOption) {
        super(date, customerName, customerEmail, vehicle);
        this.financeOption = financeOption;
    }

    public boolean isFinanceOption() { return financeOption; }
    public void setFinanceOption(boolean financeOption) { this.financeOption = financeOption; }

    public double getSalesTaxAmount() {
        double vehiclePrice = getVehicle().getPrice();
        double taxAmount = vehiclePrice * 0.05;
        return taxAmount;
    }

    public double getRecordingFee() {
        return 100.00;
    }

    public double getProcessingFee() {
        double vehiclePrice = getVehicle().getPrice();
        if (vehiclePrice < 10000) {
            return 295.00;
        } else {
            return 495.00;
        }
    }


    @Override
    public double getTotalPrice() {
        return getVehicle().getPrice() + getSalesTaxAmount() + getRecordingFee() + getProcessingFee();
    }

    @Override
    public double getMonthlyPayment() {
        if (!financeOption) return 0.00;

        double totalPrice = getTotalPrice();
        double annualRate;
        int months;

        if (totalPrice >= 10000) {
            annualRate = 4.25 / 100;
            months = 48;
        } else {
            annualRate = 5.25 / 100;
            months = 24;
        }

        double monthlyRate = annualRate / 12;
        return totalPrice * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);
    }
}

