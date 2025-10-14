package org.prudhviraj.parking_lot.strategies;

import org.prudhviraj.parking_lot.models.ParkingLot;
import org.prudhviraj.parking_lot.models.ParkingSpot;
import org.prudhviraj.parking_lot.models.Vehicle;

/// Always assign to the lowest-numbered operational floor with availability.
public class LowestFloorFirstStrategy implements ParkingSpotAssignmentStrategy {
    @Override
    public ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        return null;
    }
}