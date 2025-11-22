package org.example.entity.vehicle;

import org.example.enums.VehicleType;

public class Bus extends Vehicle {
    public Bus(String licensePlate) {
        super(licensePlate, VehicleType.BUS);
    }
}