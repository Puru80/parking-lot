package org.example;

import org.example.entity.ParkingLot;
import org.example.entity.Ticket;
import org.example.service.FeeStrategy;

import java.time.LocalDateTime;

public class ExitGate {
    private final FeeStrategy feeStrategy;
    private final ParkingLot parkingLot;

    // Inject the strategy (Dependency Injection)
    public ExitGate(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
        this.parkingLot = ParkingLot.getInstance();
    }

    public Ticket processExit(String ticketId) {
        Ticket ticket = parkingLot.getTicket(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket not found: " + ticketId);
        }

        // 1. Set Exit Time
        ticket.setExitTime(LocalDateTime.now());

        // 2. Calculate Fee using the Strategy
        double fee = feeStrategy.calculateFee(ticket);
        ticket.setFee(fee);

        // 3. Free the spot in the system
        parkingLot.exitVehicle(ticketId);

        System.out.println("Exit processed. Fee: $" + fee);
        return ticket;
    }
}