package org.example.building;

import org.example.enums.ParkingSpotType;
import org.example.enums.VehicleType;
import org.example.vehicles.Vehicle;

public abstract class ParkingSpot {
    private int parkingSpotId;
    private ParkingSpotType spotType;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSpot(int parkingSpotId, ParkingSpotType spotType) {
        this.parkingSpotId = parkingSpotId;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public abstract boolean canParkVehicle(VehicleType vehicleType);

    public synchronized void parkVehicle(Vehicle vehicle) {
        if(isOccupied) {
            System.out.println("Parking spot is not available.");
            return;
        }
        if(!canParkVehicle(vehicle.getVehicleType())) {
            System.out.println("We cannot park vehicle here.");
            return;
        }
        this.vehicle = vehicle;
        this.isOccupied = true;
        System.out.println("You have successfully parked vehicle.");
    }

    public synchronized void vacate() {
        if(!isOccupied) {
            System.out.println("Parking spot is already vacate.");
            return;
        }

        this.isOccupied = true;
        this.vehicle = null;
        System.out.println("Parking spot is vacate now.");
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getParkingSpotId() {
        return parkingSpotId;
    }

    public ParkingSpotType getSpotType() {
        return spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public VehicleType getVehicleType() {
        return vehicle.getVehicleType();
    }

    public double getPrice(ParkingSpot parkingSpot) {
        return 10.0;
    }

    public ParkingSpotType getParkingSpotType() {
        return spotType;
    }
}
