package org.example;

import org.example.entity.ParkingLot;
import org.example.entity.Ticket;
import org.example.entity.vehicle.Vehicle;

public class EntryGate {
    private final String gateId;
    private final ParkingLot parkingLot;

    public EntryGate(String gateId) {
        this.gateId = gateId;
        this.parkingLot = ParkingLot.getInstance();
    }

    public Ticket generateTicket(Vehicle vehicle) {
        // 1. (Optional) We could check the DisplayBoard here first
        // to give an immediate "FULL" message without trying to park.
        // But relying on parkVehicle() to throw an exception is also valid and safer.

        try {
            Ticket ticket = parkingLot.parkVehicle(vehicle);
            System.out.println("Gate " + gateId + ": Ticket issued. ID: " + ticket.getTicketId());
            return ticket;
        } catch (IllegalStateException e) {
            System.out.println("Gate " + gateId + ": Parking failed. " + e.getMessage());
            return null; // or throw exception up to the UI
        }
    }
}
