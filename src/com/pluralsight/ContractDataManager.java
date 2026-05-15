package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractDataManager {
    try {
        BufferedWriter buffWriter = new BufferedWriter(new FileWriter("src/main/resources/contracts.csv", true));

        if (contract instanceof SalesContract) {
            SalesContract sc = (SalesContract) contract;
            String line = "SALE"
                    + "|" + sc.getDate()
                    + "|" + sc.getCustomerName()
                    + "|" + sc.getCustomerEmail()
                    + "|" + sc.getVehicle().getVin()
                    + "|" + sc.getVehicle().getYear()
                    + "|" + sc.getVehicle().getMake()
                    + "|" + sc.getVehicle().getModel()
                    + "|" + sc.getVehicle().getVehicleType()
                    + "|" + sc.getVehicle().getColor()
                    + "|" + sc.getVehicle().getOdometer()
                    + "|" + sc.getVehicle().getPrice()
                    + "|" + sc.getSalesTaxAmount()
                    + "|" + sc.getRecordingFee()
                    + "|" + sc.getProcessingFee()
                    + "|" + sc.getTotalPrice()
                    + "|" + (sc.isFinanceOption() ? "YES" : "NO")
                    + "|" + sc.getMonthlyPayment();
            buffWriter.write(line);
            buffWriter.newLine();

        } else if (contract instanceof LeaseContract) {
            LeaseContract lc = (LeaseContract) contract;
            String line = "LEASE"
                    + "|" + lc.getDate()
                    + "|" + lc.getCustomerName()
                    + "|" + lc.getCustomerEmail()
                    + "|" + lc.getVehicle().getVin()
                    + "|" + lc.getVehicle().getYear()
                    + "|" + lc.getVehicle().getMake()
                    + "|" + lc.getVehicle().getModel()
                    + "|" + lc.getVehicle().getVehicleType()
                    + "|" + lc.getVehicle().getColor()
                    + "|" + lc.getVehicle().getOdometer()
                    + "|" + lc.getVehicle().getPrice()
                    + "|" + lc.getExpectedEndingValue()
                    + "|" + lc.getLeaseFee()
                    + "|" + lc.getTotalPrice()
                    + "|" + lc.getMonthlyPayment();
            buffWriter.write(line);
            buffWriter.newLine();
        }

        buffWriter.close();

    } catch (IOException e) {
        e.printStackTrace();
    }
}

