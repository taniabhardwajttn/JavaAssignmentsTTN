public class Q8 {

    public static void main(String[] args) {

        System.out.println(processOrderStatus(OrderStatus.PENDING));
        System.out.println(processOrderStatus(OrderStatus.PROCESSING));
        System.out.println(processOrderStatus(OrderStatus.SHIPPED));
        System.out.println(processOrderStatus(OrderStatus.DELIVERED));
        System.out.println(processOrderStatus(OrderStatus.CANCELLED));
        System.out.println(processOrderStatus(OrderStatus.REFUNDED));
    }

    public static String processOrderStatus(OrderStatus status) {

        return switch (status) {

            case PENDING ->
                    "Order is awaiting confirmation.";

            case PROCESSING ->
                    "Order is being prepared.";

            case SHIPPED ->
                    "Order has been dispatched.";

            case DELIVERED -> {
                String message = "Order has been successfully delivered.";
                yield message;
            }

            case CANCELLED -> {
                String message = "Order has been canceled.";
                yield message;
            }

            case REFUNDED -> {
                String message = "Refund has been issued for the order.";
                yield message;
            }
        };
    }
}

/* Enum must be defined */
enum OrderStatus {
    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    REFUNDED
}
