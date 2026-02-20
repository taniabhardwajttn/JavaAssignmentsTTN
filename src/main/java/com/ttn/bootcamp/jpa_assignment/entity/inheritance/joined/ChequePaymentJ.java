package com.ttn.bootcamp.jpa_assignment.entity.inheritance.joined;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class ChequePaymentJ extends PaymentJ {

    private String chequeNumber;
}
