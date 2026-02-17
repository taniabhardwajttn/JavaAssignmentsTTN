package com.demo.service;

import com.demo.domain.Order;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;   // real object

    @Mock
    private EmailService emailService;   // fake (mock) object

    @Test
    public void testPlaceOrder_withCC() {

        // create order
        Order order = new Order(1, "Phone", 100.0);

        // tell mock what to return
        when(emailService.sendEmail(order, "cc@gmail.com")).thenReturn(true);

        // call method
        boolean result = orderService.placeOrder(order, "cc@gmail.com");

        // check result
        assertTrue(result);
        assertEquals(120.0, order.getPriceWithTax(), 0.0);
        assertTrue(order.isCustomerNotified());

        // check email service was called
        verify(emailService).sendEmail(order, "cc@gmail.com");
    }

    @Test
    public void testCustomerNotNotified_whenEmailFails() {

        Order order = new Order(1, "Tablet", 200.0);

        when(emailService.sendEmail(order, "cc@gmail.com")).thenReturn(false);

        boolean result = orderService.placeOrder(order, "cc@gmail.com");

        assertFalse(result);
        assertFalse(order.isCustomerNotified());

        verify(emailService).sendEmail(order, "cc@gmail.com");
    }

}
