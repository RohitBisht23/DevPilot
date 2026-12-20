package org.example.fairCalculation;

import org.example.building.ParkingSpot;
import org.example.vehicles.Vehicle;

public interface FairCalculation {
    public double calculateFair(double totalVehicleParkedHour, ParkingSpot parkingSpot);
}
