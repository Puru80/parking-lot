package org.example.entity;

import org.example.DisplayBoard;
import org.example.entity.parkingspot.ParkingSpot;
import org.example.entity.vehicle.Vehicle;
import org.example.service.DefaultAllocationStrategy;
import org.example.service.ParkingSpotAllocationStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {
    // Singleton Instance
    private static ParkingLot instance;

    private final List<ParkingFloor> floors;
    private final Map<String, Ticket> activeTickets;

    private final DisplayBoard displayBoard;
    private ParkingSpotAllocationStrategy allocationStrategy;

    // Private constructor
    private ParkingLot() {
        this.floors = new ArrayList<>();
        this.activeTickets = new ConcurrentHashMap<>();
        this.displayBoard = new DisplayBoard();
        this.allocationStrategy = new DefaultAllocationStrategy();
    }

    public void setAllocationStrategy(ParkingSpotAllocationStrategy strategy) {
        this.allocationStrategy = strategy;
    }

    public DisplayBoard getDisplayBoard() {
        return displayBoard;
    }

    // Singleton Accessor
    public static synchronized ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    /**
     * The Main Entry logic.
     * 1. Finds a spot across all floors.
     * 2. Creates a Ticket.
     * 3. Stores the ticket.
     */
    public Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> spot = allocationStrategy.findSpot(vehicle, floors);

            if (spot.isPresent()) {
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, vehicle, spot.get());
                activeTickets.put(ticketId, ticket);
                System.out.println("Vehicle " + vehicle.getLicensePlate() + " parked at Spot " + spot.get().getSpotId());
                return ticket;
            }
        }
        throw new IllegalStateException("Parking Lot is Full for vehicle type: " + vehicle.getType());
    }

    /**
     * The Main Exit logic (Part 1: Releasing the spot).
     * Fee calculation will happen in the ExitGate, but this handles the inventory.
     */
    public void exitVehicle(String ticketId) {
        if (!activeTickets.containsKey(ticketId)) {
            throw new IllegalArgumentException("Invalid Ticket ID");
        }

        Ticket ticket = activeTickets.get(ticketId);
        ParkingSpot spot = ticket.getParkingSpot();

        // Find the floor this spot belongs to (In a real DB, we'd query by ID)
        // Here, we just assume we can free the spot object directly or pass it to a floor manager.
        // Since our spot object tracks its own state, we can free it directly,
        // but sticking to the hierarchy, we should ask the floor to do it.
        spot.free();

        activeTickets.remove(ticketId);
        System.out.println("Vehicle " + ticket.getVehicle().getLicensePlate() + " left Spot " + spot.getSpotId());
    }

    public Ticket getTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }
}
