package org.example.entity.parkingspot;

import org.example.enums.SpotType;
import org.example.enums.VehicleType;

public class SmallSpot extends ParkingSpot {
    public SmallSpot(String spotId) {
        super(spotId, SpotType.SMALL);
    }

    @Override
    public boolean canFit(VehicleType vehicleType) {
        return vehicleType == VehicleType.MOTORCYCLE;
    }
}