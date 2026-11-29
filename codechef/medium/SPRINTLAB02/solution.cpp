    @ServiceActivator(inputChannel = "orderChannel")
    public void handleOrder(Message<String> message) {

        String orderId = message.getPayload();

        String customerName = (String) message.getHeaders().get("customerName");

        Double amount = (Double) message.getHeaders().get("amount");

        System.out.println("\n===== MESSAGE CONSUMER OUTPUT =====");

        System.out.println("Order ID: " + orderId);

        System.out.println("Customer Name: " + customerName);

        System.out.println("Amount: " + amount);

        System.out.println("Order processed successfully.");

        System.out.println("===================================\n");
    }
}


