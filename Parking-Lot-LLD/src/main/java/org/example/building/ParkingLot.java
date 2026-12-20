package org.example.building;


import org.example.gates.EntryGate;
import org.example.gates.ExistGate;
import org.example.enums.VehicleType;
import org.example.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingFloor> floors = new ArrayList<>();
    private EntryGate entryGate;
    private ExistGate existGate;

    public ParkingLot(List<ParkingFloor> parkingFloor, EntryGate entryGate, ExistGate existGate) {
        this.floors = parkingFloor;
        this.entryGate = entryGate;
        this.existGate = existGate;
    }

    private ParkingSpot findAvailableParkingSpot(VehicleType vehicleType) {
        for(ParkingFloor floor : floors) {
            ParkingSpot spot = floor.getAvailableParkingSpot(vehicleType);
            if(spot == null) {
                System.out.println("No parking spot available this time.");
                return null;
            }
            return spot;
        }
        return null;
    }

    public ParkingSpot park(Vehicle vehicle) {
        ParkingSpot parkingSpot = findAvailableParkingSpot(vehicle.getVehicleType());

        if(parkingSpot == null) {
            return null;
        }

        parkingSpot.parkVehicle(vehicle);
        return parkingSpot;
    }

    public void vacate(ParkingSpot parkingSpot, Vehicle vehicle) {
        if(parkingSpot != null && parkingSpot.getVehicle().getVehicleType() == vehicle.getVehicleType()) {
            parkingSpot.vacate();
        } else {
            System.out.println("Invalid vehicle or spot type.");
        }
    }
}
