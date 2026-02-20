package com.ttn.bootcamp.jpa_assignment.entity.inheritance.tableperclass;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class ChequePaymentTPC extends PaymentTPC {

    private String chequeNumber;
}
