package com.ttn.bootcamp.jpa_assignment.entity.inheritance.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@DiscriminatorValue("CARD")
@Data
public class CardPaymentST extends PaymentST {

    private String cardNumber;
}
