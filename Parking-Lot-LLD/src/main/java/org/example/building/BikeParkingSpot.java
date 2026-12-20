package org.example.building;

import org.example.enums.ParkingSpotType;
import org.example.enums.VehicleType;

public class BikeParkingSpot extends ParkingSpot{

    private final static double PRICE = 10.0;

    public BikeParkingSpot(int parkingSpotId) {
        super(parkingSpotId, ParkingSpotType.BIKE);
    }

    @Override
    public boolean canParkVehicle(VehicleType vehicleType) {
        if(vehicleType == VehicleType.BIKE) {
            return true;
        }
        return false;
    }

    public double getPrice() {
        return getPrice();
    }
}
