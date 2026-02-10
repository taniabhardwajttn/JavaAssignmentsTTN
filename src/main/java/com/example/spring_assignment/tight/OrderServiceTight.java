package com.example.spring_assignment.tight;

public class OrderServiceTight {

    public void placeOrder() {
        // Tightly coupled
        PaymentServiceTight paymentService = new PaymentServiceTight();
        paymentService.pay();
    }
}
