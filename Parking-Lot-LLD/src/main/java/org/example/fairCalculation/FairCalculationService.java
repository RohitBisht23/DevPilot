package org.example.fairCalculation;

import org.example.Ticket;
import org.example.building.ParkingSpot;
import org.example.vehicles.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class FairCalculationService {
    private FairCalculation fairCalculation;

    public FairCalculationService(FairCalculation fairCalculation) {
        this.fairCalculation = fairCalculation;
    }

    public double calculateFair(Ticket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = LocalDateTime.now();
        ParkingSpot spot = ticket.getParkingSpot();

        Duration duration = Duration.between(entryTime, exitTime);
        double totalParkingHours = duration.toMinutes() / 60.0 + 22.0; //Here added 22 for making exist time after 22 hour of entry time

        System.out.println("Your total parking hours :"+totalParkingHours);
        System.out.println("Calculating your fair.....");

        double totalFair = fairCalculation.calculateFair(totalParkingHours, spot);
        return totalFair;
    }
}
