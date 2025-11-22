package org.example.entity;

import org.example.DisplayBoard;
import org.example.entity.parkingspot.ParkingSpot;
import org.example.entity.vehicle.Vehicle;
import org.example.enums.SpotType;
import org.example.enums.VehicleType;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingFloor {
    private final int floorNumber;
    // Partition spots by type for faster lookups
    private final Map<SpotType, List<ParkingSpot>> spots;
    private final DisplayBoard displayBoard;

    public ParkingFloor(int floorNumber, DisplayBoard displayBoard) {
        this.floorNumber = floorNumber;
        this.displayBoard = displayBoard;
        this.spots = new ConcurrentHashMap<>();
        // Initialize lists
        spots.put(SpotType.SMALL, new ArrayList<>());
        spots.put(SpotType.MEDIUM, new ArrayList<>());
        spots.put(SpotType.LARGE, new ArrayList<>());
    }

    public void addSpot(ParkingSpot spot) {
        spots.get(spot.getSpotType()).add(spot);
        displayBoard.update(floorNumber, spot.getSpotType(), 1);
    }

    /**
     * Attempts to allocate a spot on this floor for the given vehicle.
     * Synchronized to prevent double-booking on this floor.
     */
    public synchronized Optional<ParkingSpot> allocateSpot(Vehicle vehicle) {
        List<SpotType> preferredTypes = getPreferredSpotTypes(vehicle.getType());

        for (SpotType type : preferredTypes) {
            List<ParkingSpot> spotsOfType = spots.get(type);

            for (ParkingSpot spot : spotsOfType) {
                if (spot.isFree()) {
                    spot.occupy(vehicle);
                    displayBoard.update(floorNumber, spot.getSpotType(), -1);
                    return Optional.of(spot);
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Frees a spot.
     */
    public synchronized void releaseSpot(ParkingSpot spot) {
        spot.free();
        displayBoard.update(floorNumber, spot.getSpotType(), 1);
    }

    public Optional<ParkingSpot> findSpot(Vehicle vehicle) {
        return allocateSpot(vehicle); // Reusing existing logic for now
    }

    // Helper to define the hierarchy of spot checking
    private List<SpotType> getPreferredSpotTypes(VehicleType type) {
        switch (type) {
            case MOTORCYCLE:
                return Arrays.asList(SpotType.SMALL, SpotType.MEDIUM, SpotType.LARGE);
            case CAR:
                return Arrays.asList(SpotType.MEDIUM, SpotType.LARGE);
            case BUS:
                return Collections.singletonList(SpotType.LARGE);
            default:
                return Collections.emptyList();
        }
    }
}
