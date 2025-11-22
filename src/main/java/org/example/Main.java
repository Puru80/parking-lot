package org.example;

import org.example.entity.ParkingFloor;
import org.example.entity.ParkingLot;
import org.example.entity.Ticket;
import org.example.entity.parkingspot.MediumSpot;
import org.example.entity.vehicle.Car;
import org.example.entity.vehicle.Vehicle;
import org.example.service.HourlyFeeStrategy;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize System
        ParkingLot lot = ParkingLot.getInstance();

        // Setup Floors
        ParkingFloor floor1 = new ParkingFloor(1, lot.getDisplayBoard());
        floor1.addSpot(new MediumSpot("F1-M1"));
        floor1.addSpot(new MediumSpot("F1-M2"));
        lot.addFloor(floor1);

        // 2. Create Gates
        EntryGate northGate = new EntryGate("North-01");
        EntryGate southGate = new EntryGate("South-01");
        ExitGate exitGate = new ExitGate(new HourlyFeeStrategy());

        System.out.println("\n--- MORNING RUSH ---");

        // 3. Vehicles arrive at different gates
        Vehicle car1 = new Car("UP-32-0001");
        Vehicle car2 = new Car("MH-12-9999");
        Vehicle car3 = new Car("KA-05-5555");

        // North Gate processes Car 1
        Ticket t1 = northGate.generateTicket(car1);

        // South Gate processes Car 2
        Ticket t2 = southGate.generateTicket(car2);

        // North Gate tries to process Car 3 (Should fail, only 2 spots)
        Ticket t3 = northGate.generateTicket(car3);

        System.out.println("\n--- DISPLAY BOARD CHECK ---");
        lot.getDisplayBoard().showAvailability();

        System.out.println("\n--- CAR 1 LEAVING ---");
        exitGate.processExit(t1.getTicketId());

        System.out.println("\n--- CAR 3 RETRYING ---");
        // Now space is available
        Ticket t3_retry = northGate.generateTicket(car3);
    }
}