
@Component
public class OrderProducer {

    private final MessageChannel orderChannel;

    public OrderProducer(MessageChannel orderChannel) {
        this.orderChannel = orderChannel;
    }

    public void sendOrder(String orderId, String customerName, double amount) {

        Message<String> message = MessageBuilder
                .withPayload(orderId)
                .setHeader("eventType", "ORDER_CREATED")
                .setHeader("customerName", customerName)
                .setHeader("amount", amount)
                .build();

        orderChannel.send(message);
    }
}


