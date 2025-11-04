package com.example.demo.rest;

import org.springframework.web.bind.annotation.*;
import com.example.demo.request.Passenger;
import com.example.demo.response.Ticket;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
public class handler {

    private final Map<Integer, Ticket> tickets = new HashMap<>();

    @PostMapping(
        value = "/ticket",
        consumes = {"application/xml", "application/json"},
        produces = {"application/xml", "application/json"}
    )
    public Ticket bookTicket(@RequestBody Passenger passenger) {
        Ticket ticket = new Ticket();
        Random random = new Random();
        int ticketId = random.nextInt(1000);

        ticket.setTicketId(ticketId);
        ticket.setFrom(passenger.getFrom());
        ticket.setTo(passenger.getTo());
        ticket.setTrainNum(passenger.getTrainNumber());
        ticket.setTicketCost(new BigDecimal("15000.00")); // Corrected to use BigDecimal
        ticket.setTicketStatus("Confirmed");

        tickets.put(ticketId, ticket);
        return ticket;
    }

    @GetMapping(
        value = "/ticket/{ticketId}",
        produces = {"application/xml", "application/json"}
    )
    public Ticket getTicket(@PathVariable int ticketId) {
        if (!tickets.containsKey(ticketId)) {
            throw new RuntimeException("Ticket not found for ID: " + ticketId);
        }
        return tickets.get(ticketId);
    }
}
