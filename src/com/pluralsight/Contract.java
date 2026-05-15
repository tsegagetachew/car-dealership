package com.pluralsight;

public class Contract {
    private String date;
    private String customerName;
    private String customerEmail;
    private Vehicle vehicle;

    public Contract(String date, String customerName, String customerEmail, Vehicle vehicle) {
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vehicle = vehicle;
    }

        public String getDate() { return date; }
        public String getCustomerName() { return customerName; }
        public String getCustomerEmail() { return customerEmail; }
        public Vehicle getVehicle() { return vehicle; }

        public void setDate(String date) { this.date = date; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
        public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

        public abstract double getTotalPrice();
        public abstract double getMonthlyPayment();
}
