package com.demo.service;

import com.demo.domain.Order;
import org.junit.Test;

import static org.junit.Assert.*;

public class EmailServiceTest {

    @Test
    public void testSendEmail_withCC() {
        EmailService emailService = new EmailService();
        Order order = new Order(1, "Phone", 100);

        boolean result = emailService.sendEmail(order, "cc@gmail.com");

        assertTrue(result);
        assertTrue(order.isCustomerNotified());
    }

    @Test(expected = RuntimeException.class)
    public void testSendEmail_withoutCC() {
        EmailService emailService = new EmailService();
        Order order = new Order(1, "Phone", 100);

        emailService.sendEmail(order);   // will throw exception
    }
}
