package org.example.gates;

import org.example.Ticket;
import org.example.building.ParkingLot;
import org.example.fairCalculation.FairCalculation;
import org.example.fairCalculation.FairCalculationService;
import org.example.payments.PaymentService;
import org.example.repository.TicketRepository;

import java.time.Duration;
import java.time.LocalDateTime;

public class ExistGate {
    private  ParkingLot parkingLot;
    private TicketRepository ticketRepository;
    private PaymentService paymentService;
    private FairCalculationService fairCalculationService;


    public ExistGate(TicketRepository ticketRepository, PaymentService paymentService, FairCalculationService fairCalculationService) {

        this.fairCalculationService = fairCalculationService;
        this.paymentService = paymentService;
        this.ticketRepository = ticketRepository;
    }

    public void setParkingLot(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public void processExistRequest(String ticketId) {
        //check ticket
        Ticket ticket = ticketRepository.getTicketByTicketId(ticketId);
        if(ticket == null) {
            System.out.println("Ticket does not exist. You maybe can have panelty");
        }

        double totalFair = fairCalculationService.calculateFair(ticket);
        System.out.println("Your total fair is :"+totalFair);

        System.out.println("Paying process......");
        paymentService.payYouCalculatedFair(totalFair);
        System.out.println("Thank you.. Please visit again....");

    }
}
