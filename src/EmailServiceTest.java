import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// test class for EmailService
class EmailServiceTest {

    // test verifies that sendEmail(order) without CC
    // throws a RuntimeException
    @Test
    void testSendEmailWithoutCC_shouldThrowException() {
        // create EmailService instance and Order object
        EmailService emailService = EmailService.getInstance();
        Order order = new Order(1, "Pen", 100);

        // verify that RuntimeException is thrown
        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> emailService.sendEmail(order)
        );

        // verify exception message
        assertEquals("An Exception Occurred", ex.getMessage());
    }

    // test verifies that when sendEmail(order) fails,
    // the customer notification flag remains false
    @Test
    void testSendEmailWithoutCC_customerNotifiedFalse() {
        // Arrange
        EmailService emailService = EmailService.getInstance();
        Order order = new Order(1, "Notebook", 200);

        //call sendEmail which throws exception
        try {
            emailService.sendEmail(order);
        } catch (RuntimeException e) {
            // Exception is expected, so we ignore it
        }

        //customer should not be notified
        assertFalse(order.isCustomerNotified());
    }

    // test verifies that sendEmail(order, cc)
    // returns true when CC is provided
    @Test
    void testSendEmailWithCC_shouldReturnTrue() {
        // Arrange
        EmailService emailService = EmailService.getInstance();
        Order order = new Order(2, "Laptop", 50000);

        // Act
        boolean result = emailService.sendEmail(order, "cc@test.com");

        // Assert
        assertTrue(result);
    }

    // test verifies that sendEmail(order, cc)
    // sets customer notification flag to true
    @Test
    void testSendEmailWithCC_customerNotifiedTrue() {
        // Arrange
        EmailService emailService = EmailService.getInstance();
        Order order = new Order(1, "Mouse", 1000);

        // Act
        emailService.sendEmail(order, "cc@test.com");

        // Assert: customer should be notified
        assertTrue(order.isCustomerNotified());
    }
}
