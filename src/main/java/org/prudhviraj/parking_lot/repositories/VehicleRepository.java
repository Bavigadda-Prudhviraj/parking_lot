package org.prudhviraj.parking_lot.repositories;

import org.prudhviraj.parking_lot.models.Vehicle;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VehicleRepository {
    //output vehicle object will have ID assigned id wont be there in input
    public Vehicle save(Vehicle vehicle) {
        return null;
    }

    public Optional<Vehicle> findVehicleByVehicleNumber(String vehicleNumber) {
        return Optional.empty();
    }
    Optional<Vehicle> findVehicleById(long id) {
        return Optional.empty();
    }
}
