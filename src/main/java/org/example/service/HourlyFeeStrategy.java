package org.example.service;

import org.example.entity.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements FeeStrategy {

    private static final double MOTORCYCLE_RATE = 10.0;
    private static final double CAR_RATE = 20.0;
    private static final double BUS_RATE = 50.0;

    @Override
    public double calculateFee(Ticket ticket) {
        LocalDateTime entry = ticket.getEntryTime();
        LocalDateTime exit = ticket.getExitTime();

        // Calculate duration in hours (ceil to the nearest hour)
        long durationMinutes = Duration.between(entry, exit).toMinutes();
        long hours = (long) Math.ceil(durationMinutes / 60.0);

        // Minimum 1 hour charge
        if (hours == 0) hours = 1;

        switch (ticket.getVehicle().getType()) {
            case MOTORCYCLE:
                return hours * MOTORCYCLE_RATE;
            case CAR:
                return hours * CAR_RATE;
            case BUS:
                return hours * BUS_RATE;
            default:
                return 0.0;
        }
    }
}
