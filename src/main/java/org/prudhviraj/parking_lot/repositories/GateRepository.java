package org.prudhviraj.parking_lot.repositories;

import org.prudhviraj.parking_lot.models.Gate;

import java.util.HashMap;
import java.util.Optional;

public class GateRepository {
    //assume this is a database
    private HashMap<Long, Gate> gates = new HashMap<>();
    //CRUD operations
    public Optional<Gate> findGateById(long id){
        return Optional.ofNullable(gates.get(id));
    }
}
