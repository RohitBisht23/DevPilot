package org.example.building;

import org.example.enums.ParkingSpotType;
import org.example.enums.VehicleType;
import org.example.vehicles.Vehicle;

public class CarParkingSpot extends ParkingSpot{

    private final static double PRICE = 20.0;

    public CarParkingSpot(int parkingSpotId) {
        super(parkingSpotId, ParkingSpotType.CAR);
    }

    @Override
    public boolean canParkVehicle(VehicleType vehicleType) {
        if(vehicleType == VehicleType.CAR) {
            return true;
        }
        return false;
    }

    public double getPrice() {
        return PRICE;
    }
}
