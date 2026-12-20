package org.example;

import org.example.building.ParkingSpot;
import org.example.enums.VehicleType;
import org.example.vehicles.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;

    public Ticket(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.ticketId = "1";
        this.entryTime = LocalDateTime.now();
        this.parkingSpot = null;
        System.out.println("Your ticket Id :"+ticketId);
    }

    public void setParkingSpot(ParkingSpot spot) {
        this.parkingSpot = spot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
}
