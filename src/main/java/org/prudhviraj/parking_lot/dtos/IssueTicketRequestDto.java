package org.prudhviraj.parking_lot.dtos;

import lombok.Getter;
import lombok.Setter;
import org.prudhviraj.parking_lot.models.ParkingSpotStrategyType;
import org.prudhviraj.parking_lot.models.VehicleType;

@Setter
@Getter
public class IssueTicketRequestDto {

    private String vehicleNumber;
    private String vehicleOwnerName;
    private VehicleType vehicleType;
    private long gateId;
    private long operatorId;
    private ParkingSpotStrategyType parkingSpotStrategyType;
}
