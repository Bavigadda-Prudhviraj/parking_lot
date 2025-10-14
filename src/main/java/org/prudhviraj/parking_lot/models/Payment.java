package org.prudhviraj.parking_lot.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Payment extends BaseModel {
    private double amount;
    private Date date;
    private PaymentStatus paymentStatus;
    private PaymentMode paymentMode;
    private String referenceNumber;
}
