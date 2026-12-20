package org.example.repository;

import org.example.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {
    private Map<String , Ticket> ticketMapRepo = new HashMap<>();

    public void saveTicket(Ticket ticket) {
        ticketMapRepo.put(ticket.getTicketId(), ticket);
    }

    public Ticket getTicketByTicketId(String ticketId) {
        return ticketMapRepo.get(ticketId);
    }
}
