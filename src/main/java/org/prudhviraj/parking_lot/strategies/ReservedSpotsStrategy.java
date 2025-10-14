package org.prudhviraj.parking_lot.strategies;

import org.prudhviraj.parking_lot.models.ParkingLot;
import org.prudhviraj.parking_lot.models.ParkingSpot;
import org.prudhviraj.parking_lot.models.Vehicle;
/// Assign only to reserved spots (e.g., VIPs, disabled customers).
public class ReservedSpotsStrategy implements ParkingSpotAssignmentStrategy {
    @Override
    public ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        return null;
    }
}
