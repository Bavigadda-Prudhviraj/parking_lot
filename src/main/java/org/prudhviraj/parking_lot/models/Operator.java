package org.prudhviraj.parking_lot.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Operator extends BaseModel{
    private long employeeId;
    private String employeeName;
    private String employeeEmail;
}
