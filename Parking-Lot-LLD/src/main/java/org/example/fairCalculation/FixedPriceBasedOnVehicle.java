package org.example.fairCalculation;

import org.example.building.ParkingSpot;
import org.example.vehicles.Vehicle;

public class FixedPriceBasedOnVehicle implements FairCalculation{
    @Override
    public double calculateFair(double totalVehicleParkedHour, ParkingSpot spot) {
        double getFixedPricePerHour = spot.getPrice(spot);
        return getFixedPricePerHour * totalVehicleParkedHour;
    }
}
