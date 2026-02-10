package com.example.spring_assignment.loose;

import org.springframework.stereotype.Component;

@Component
public class UpiPaymentService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Payment done using UPI");
    }
}
