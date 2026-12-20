package org.example.building;

import org.example.enums.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private List<ParkingSpot> floors;
    private int floorNumber;

    public ParkingFloor(int floorNumber, int numberOfBikeParkingSpot, int numberOfCarParkingSpot, int numberOfTruckParkingSpot) {
        this.floors = new ArrayList<>();
        this.floorNumber = floorNumber;
        //bike
        for(int i=0; i<numberOfBikeParkingSpot; i++) {
            floors.add(new BikeParkingSpot(i+1));
        }

        //Car
        for(int i=numberOfBikeParkingSpot; i<numberOfCarParkingSpot+numberOfBikeParkingSpot; i++) {
            floors.add(new CarParkingSpot(i+1));
        }

        //Truck
        for(int i=numberOfTruckParkingSpot; i<numberOfBikeParkingSpot+numberOfCarParkingSpot+numberOfTruckParkingSpot; i++) {
            floors.add(new TruckParkingSpot(i+1));
        }
    }

    public ParkingSpot getAvailableParkingSpot(VehicleType vehicleType) {
        for(ParkingSpot spot : floors) {
            if(!spot.isOccupied() && spot.getParkingSpotType().name().equals(vehicleType.name())) {
                return spot;
            }
        }
        return null;
    }

    public List<ParkingSpot> getFloors() {
        return floors;
    }
}
