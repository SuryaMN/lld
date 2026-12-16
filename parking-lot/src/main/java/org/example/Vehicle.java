package org.example;

public class Vehicle {

    private String vehicleID;
    private VehicleType vehicleType;

    public Vehicle(String vehicleID, VehicleType vehicleType) {
        this.vehicleID = vehicleID;
        this.vehicleType = vehicleType;
    }

    public String getVehicleID() {
        return vehicleID;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
