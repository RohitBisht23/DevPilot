package org.example.building;

import org.example.enums.ParkingSpotType;
import org.example.enums.VehicleType;

public class TruckParkingSpot extends ParkingSpot{

    private final static double PRICE = 27.0;

    public TruckParkingSpot(int parkingSpotId) {
        super(parkingSpotId, ParkingSpotType.TRUCK);
    }

    @Override
    public boolean canParkVehicle(VehicleType vehicleType) {
        return vehicleType == VehicleType.TRUCK;
    }

    public double getPrice() {
        return PRICE;
    }
}
