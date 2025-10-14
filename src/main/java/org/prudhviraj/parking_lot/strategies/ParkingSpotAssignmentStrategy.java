package org.prudhviraj.parking_lot.strategies;

import org.prudhviraj.parking_lot.models.ParkingLot;
import org.prudhviraj.parking_lot.models.ParkingSpot;
import org.prudhviraj.parking_lot.models.Vehicle;

import java.util.List;

public interface ParkingSpotAssignmentStrategy {
    ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot);
}
