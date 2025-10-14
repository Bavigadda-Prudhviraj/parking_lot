package org.prudhviraj.parking_lot.models;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Gate extends BaseModel {
    private int gateNumber;
    private GateType gateType;
    private Operator operator;
    private GateStatus gateStatus;
    private ParkingLot parkingLot;

}
