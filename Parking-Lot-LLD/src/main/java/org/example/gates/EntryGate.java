package org.example.gates;

import org.example.Ticket;
import org.example.building.ParkingFloor;
import org.example.building.ParkingLot;
import org.example.building.ParkingSpot;
import org.example.enums.ParkingSpotType;
import org.example.enums.VehicleType;
import org.example.repository.TicketRepository;
import org.example.vehicles.BikeVehicle;
import org.example.vehicles.Vehicle;
import org.example.vehicles.VehicleFactory;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class EntryGate {

    private  ParkingLot parkingLot;
    private TicketRepository ticketRepository;


    public EntryGate( TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public void setParkingLot(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public void processVehicleParking(Scanner scanner) {
        System.out.println("Hello Vehicle to the parking building. Please enter required asked details");
        System.out.println("Please enter your vehicle type");
        System.out.println("1-> Car");
        System.out.println("2-> Bike");
        System.out.println("3-> Truck");
        int input = scanner.nextInt();

        System.out.println("Enter your vehicle number plate :");
        String numberPlate = scanner.next();

        Vehicle vehicle = null;

        if(input == 1) {
            vehicle = VehicleFactory.createVehicle(numberPlate, VehicleType.CAR);
        } else if(input == 2) {
            vehicle = VehicleFactory.createVehicle(numberPlate, VehicleType.BIKE);
        } else {
            vehicle = VehicleFactory.createVehicle(numberPlate, VehicleType.TRUCK);
        }
        ParkingSpot spot = parkingLot.park(vehicle);
        if(spot == null) {
            System.out.println("Sorry not able to process your request at this time.");
        }
        //Generate ticket
        System.out.println("Generating ticket");
        Ticket ticket = new Ticket(vehicle);
        ticket.setParkingSpot(spot);
        ticketRepository.saveTicket(ticket);
    }
}
