package org.example.service;

import org.example.entity.ParkingFloor;
import org.example.entity.parkingspot.ParkingSpot;
import org.example.entity.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class DefaultAllocationStrategy implements ParkingSpotAllocationStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(Vehicle vehicle, List<ParkingFloor> floors) {
        // Iterate floors (e.g., Ground floor first)
        for (ParkingFloor floor : floors) {
            // We still ask the floor to check its own inventory,
            // but the ORDER of floors and checks is controlled here.
            Optional<ParkingSpot> spot = floor.findSpot(vehicle);
            if (spot.isPresent()) {
                return spot;
            }
        }
        return Optional.empty();
    }
}