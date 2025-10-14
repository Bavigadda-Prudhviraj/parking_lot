package org.prudhviraj.parking_lot.services;

import org.prudhviraj.parking_lot.exceptions.GateNotFoundException;
import org.prudhviraj.parking_lot.models.*;
import org.prudhviraj.parking_lot.repositories.GateRepository;
import org.prudhviraj.parking_lot.repositories.VehicleRepository;
import org.prudhviraj.parking_lot.strategies.ParkingSpotAssignmentStrategy;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private final GateRepository gateRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingSpotAssignmentStrategy parkingSpotAssignmentStrategy;

    public TicketService(GateRepository gateRepository,
                         VehicleRepository vehicleRepository,
                         ParkingSpotAssignmentStrategy parkingSpotAssignmentStrategy) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingSpotAssignmentStrategy = parkingSpotAssignmentStrategy;
    }

    public Ticket issueTicket(String vehicleNumber, String vehicleOwnerName, VehicleType vehicleType, long gateId, long operatorId){
        Ticket ticket = new Ticket();
        ticket.setEntryTime(new Date());

        Optional<Gate> optionalGate = gateRepository.findGateById(gateId);
        if (optionalGate.isEmpty()){
            throw new GateNotFoundException("Gate does not exist with id: " + gateId);
        }
        Gate gate = optionalGate.get();
        ticket.setGate(gate);
        ticket.setOperator(gate.getOperator());



        Optional<Vehicle> optionalVehicle = vehicleRepository.findVehicleByVehicleNumber(vehicleNumber);
        Vehicle vehicle = null;
        if (optionalVehicle.isPresent()){
            ticket.setVehicle(optionalVehicle.get());
        } else {
            vehicle = new Vehicle();
            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setOwnerName(vehicleOwnerName);
            vehicle.setVehicleType(vehicleType);
            vehicle = vehicleRepository.save(vehicle);
            ticket.setVehicle(vehicle);
        }
        ParkingLot parkingLot = gate.getParkingLot();
        ParkingSpot parkingSpot = parkingSpotAssignmentStrategy.assignParkingSpot(vehicle, parkingLot);
        ticket.setParkingSpot(parkingSpot);

        return ticket;
    }
}
