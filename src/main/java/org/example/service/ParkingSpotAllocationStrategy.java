package org.example.service;

import org.example.entity.ParkingFloor;
import org.example.entity.parkingspot.ParkingSpot;
import org.example.entity.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingSpotAllocationStrategy {
    Optional<ParkingSpot> findSpot(Vehicle vehicle, List<ParkingFloor> floors);
}
