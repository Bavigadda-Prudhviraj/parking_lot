package org.prudhviraj.parking_lot.factories;

import org.prudhviraj.parking_lot.models.ParkingSpotStrategyType;
import org.prudhviraj.parking_lot.strategies.*;
import org.prudhviraj.parking_lot.strategies.ParkingSpotAssignmentStrategy;

public class ParkingSpotAssignmentStrategyFactory {

    public static ParkingSpotAssignmentStrategy getParkingSpotAssignmentStrategy(ParkingSpotStrategyType strategy) {
        switch (strategy.name()) {
            case "LeastAvailableSpots":
                return new LeastAvailableSpotsStrategy();
            case "MostAvailableSpots":
                return new MostAvailableSpotsStrategy();
            case "NearestToEntryGate":
                return new NearestToEntryGateStrategy();
            case "LowestFloorFirst":
                return new LowestFloorFirstStrategy();
            case "ReservedSpots":
                return new ReservedSpotsStrategy();
            case "VehicleTypeBased":
                return new VehicleTypeBasedStrategy();
            case "FirstAvailableSpot":
                return new FirstAvailableSpotStrategy();
            case "TimeBased":
                return new TimeBasedStrategy();
            case "ZoneBased":
                return new ZoneBasedStrategy();
            case "Randomized":
                return new RandomizedStrategy();
            default:
                throw new IllegalArgumentException("Unknown strategy: " + strategy);
        }
    }
}
