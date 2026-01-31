import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class OrderServiceTest {

    // test verifies that priceWithTax is calculated correctly
    // even when sendEmail() throws an exception
    @Test
    void testPlaceOrderPriceWithTaxCalculated() {
        // create OrderService and Order
        OrderService orderService = OrderService.getInstance();
        Order order = new Order(1, "Tablet", 20000);

        // placeOrder throws RuntimeException because sendEmail() fails
        try {
            orderService.placeOrder(order);
        } catch (RuntimeException e) {
            // Exception is expected, so we ignore it
        }

        // Assert:
        // 20% tax on 20000 = 4000
        // Final priceWithTax = 20000 + 4000 = 24000
        assertEquals(24000, order.getPriceWithTax());
    }

    // test verifies that EmailService throws RuntimeException
    // when sendEmail(order) is called without CC
    @Test
    void testSendEmailThrowsException() {


        EmailService emailService = EmailService.getInstance();
        Order order = new Order(1, "Maggi", 100);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> emailService.sendEmail(order)
        );

        assertEquals("An Exception Occurred", exception.getMessage());
    }

    // test verifies that placeOrder(order, cc)
    // returns true when email is sent successfully
    @Test
    void testPlaceOrderWithCC_shouldReturnTrue() {

        OrderService orderService = OrderService.getInstance();
        Order order = new Order(1, "Headphones", 3000);


        boolean result = orderService.placeOrder(order, "cc@test.com");


        assertTrue(result);
    }

    // test verifies that placeOrder(order, cc)
    // sets the customerNotified flag to true
    @Test
    void testPlaceOrderWithCC_customerNotifiedTrue() {

        OrderService orderService = OrderService.getInstance();
        Order order = new Order(1, "Keyboard", 4000);


        orderService.placeOrder(order, "cc@test.com");

        //customer should be notified
        assertTrue(order.isCustomerNotified());
    }
}
