package com.ttn.bootcamp.jpa_assignment.entity.inheritance.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@DiscriminatorValue("CHEQUE")
@Data
public class ChequePaymentST extends PaymentST {

    private String chequeNumber;
}
