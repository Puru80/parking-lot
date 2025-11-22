package org.example.entity.parkingspot;

import org.example.enums.SpotType;
import org.example.enums.VehicleType;

public class MediumSpot extends ParkingSpot {
    public MediumSpot(String spotId) {
        super(spotId, SpotType.MEDIUM);
    }

    @Override
    public boolean canFit(VehicleType vehicleType) {
        return vehicleType == VehicleType.MOTORCYCLE || vehicleType == VehicleType.CAR;
    }
}
