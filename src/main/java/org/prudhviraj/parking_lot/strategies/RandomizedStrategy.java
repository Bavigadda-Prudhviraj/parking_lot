package org.prudhviraj.parking_lot.strategies;

import org.prudhviraj.parking_lot.models.ParkingLot;
import org.prudhviraj.parking_lot.models.ParkingSpot;
import org.prudhviraj.parking_lot.models.Vehicle;

/// Assign a spot randomly among available options (for load testing or randomness).
public class RandomizedStrategy implements ParkingSpotAssignmentStrategy {
    @Override
    public ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        return null;
    }
}
