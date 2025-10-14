package org.prudhviraj.parking_lot.strategies;

import org.prudhviraj.parking_lot.models.ParkingLot;
import org.prudhviraj.parking_lot.models.ParkingSpot;
import org.prudhviraj.parking_lot.models.Vehicle;
///  Use different strategies based on time of day (e.g., peak vs. off-peak).
public class TimeBasedStrategy implements ParkingSpotAssignmentStrategy {
    @Override
    public ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        return null;
    }
}
