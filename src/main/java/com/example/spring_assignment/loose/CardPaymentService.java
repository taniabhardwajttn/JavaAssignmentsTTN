package com.example.spring_assignment.loose;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class CardPaymentService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Payment done using Card");
    }
}
