package org.prudhviraj.parking_lot.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Setter
@Getter
public class Bill extends BaseModel{
    private Date exitTime;
    private double amount;
    private Ticket ticket;
    private Operator operator;
    private BillStatus billStatus;
    //we will accept multiple payments like wallet+cash,wallet+card,wallet+UPI etc
    private List<Payment> payments;

}
