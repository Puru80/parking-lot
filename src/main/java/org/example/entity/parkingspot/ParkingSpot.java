package org.example.entity.parkingspot;

import org.example.entity.vehicle.Vehicle;
import org.example.enums.SpotType;
import org.example.enums.VehicleType;

public abstract class ParkingSpot {
    private final String spotId;
    private final SpotType type;
    private boolean isAvailable;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type = type;
        this.isAvailable = true;
    }

    /**
     * Checks if the spot is available and can fit the vehicle.
     */
    public boolean isFree() {
        return isAvailable;
    }

    /**
     * Abstract method to check if a specific vehicle type fits in this spot.
     * This forces concrete implementations to define their own rules.
     */
    public abstract boolean canFit(VehicleType vehicleType);

    /**
     * Occupies the spot. Synchronized to handle concurrency at the spot level.
     */
    public synchronized void occupy(Vehicle vehicle) {
        if (!canFit(vehicle.getType())) {
            throw new IllegalArgumentException("Vehicle type " + vehicle.getType() + " does not fit in " + type + " spot.");
        }
        this.parkedVehicle = vehicle;
        this.isAvailable = false;
    }

    public synchronized void free() {
        this.parkedVehicle = null;
        this.isAvailable = true;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return type;
    }
}
