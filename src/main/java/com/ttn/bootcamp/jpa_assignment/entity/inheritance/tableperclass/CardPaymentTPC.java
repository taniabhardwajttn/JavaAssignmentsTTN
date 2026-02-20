package com.ttn.bootcamp.jpa_assignment.entity.inheritance.tableperclass;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class CardPaymentTPC extends PaymentTPC {

    private String cardNumber;
}
