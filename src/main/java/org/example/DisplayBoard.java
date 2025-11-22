package org.example;

import org.example.enums.SpotType;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DisplayBoard {
    // Map<FloorNumber, Map<SpotType, Count>>
    private final Map<Integer, Map<SpotType, Integer>> availabilityMap;

    public DisplayBoard() {
        this.availabilityMap = new ConcurrentHashMap<>();
    }

    public void update(int floorNumber, SpotType type, int change) {
        availabilityMap.putIfAbsent(floorNumber, new ConcurrentHashMap<>());
        Map<SpotType, Integer> floorCounts = availabilityMap.get(floorNumber);

        // Atomic update
        floorCounts.merge(type, change, Integer::sum);

        System.out.println("--- DISPLAY BOARD UPDATE ---");
        System.out.println("Floor " + floorNumber + " " + type + ": " + floorCounts.get(type) + " spots free.");
    }

    public void showAvailability() {
        System.out.println("\n--- CURRENT AVAILABILITY ---");
        availabilityMap.forEach((floor, counts) -> {
            System.out.println("Floor " + floor + ": " + counts);
        });
    }
}