package com.emaple.parking;

public class ParkingApplication {

    public static double calculateParkingFee(String vehicleType, double hours) {

        if (hours <= 0) {
            throw new IllegalArgumentException("Parking hours must be positive");
        }

        double rate;

        if (vehicleType.equalsIgnoreCase("2-wheeler")) {
            rate = 20;
        } 
        else if (vehicleType.equalsIgnoreCase("4-wheeler")) {
            rate = 40;
        } 
        else {
            throw new IllegalArgumentException("Invalid vehicle type");
        }

        // Charge a full hour for any partial hour
        double chargedHours = Math.ceil(hours);

        return rate * chargedHours;
    }

    public static void main(String[] args) {

        String vehicleType = "2-wheeler";
        double hours = 3;

        double fee = calculateParkingFee(vehicleType, hours);

        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + hours);
        System.out.println("Total Parking Fee: Rs. " + fee);
    }
}
