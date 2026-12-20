package org.example.vehicles;

import org.example.enums.VehicleType;

public abstract class Vehicle {

    private String licensePlate;
    private VehicleType vehicleType;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.vehicleType = vehicleType;
        this.licensePlate = licensePlate;
    }

    public String getVehicleLicencePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
