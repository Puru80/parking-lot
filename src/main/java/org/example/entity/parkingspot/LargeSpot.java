package org.example.entity.parkingspot;

import org.example.enums.SpotType;
import org.example.enums.VehicleType;

public class LargeSpot extends ParkingSpot {
    public LargeSpot(String spotId) {
        super(spotId, SpotType.LARGE);
    }

    @Override
    public boolean canFit(VehicleType vehicleType) {
        // Assuming a large spot fits anything, or maybe just Buses and Cars.
        // Let's say it fits everything for maximum flexibility.
        return true;
    }
}
