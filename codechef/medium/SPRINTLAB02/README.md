# SPRINTLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Receive and Process a Spring Message

In Spring Integration, a message consumer receives messages from a `MessageChannel` and processes their payload and headers. In this lab, you will configure a consumer to receive an order message and extract the information it contains.

 **Project Files** 
The project contains the following important files:

- OrderConsumer.java - You will implement the message consumer logic in this file.
- IntegrationConfig.java - Configures the orderChannel used to receive messages.
- MessageConsumerDemo.java - Creates and sends a sample order message to the channel.
- DemoApplication.java - Starts the Spring Boot application.

 **Note:**  Do not modify the other files. Your task is only to complete `OrderConsumer.java` - do not rename the class or change `handleOrder()`'s name, parameters, or return type. You will need to add one annotation (and its import) above the method, as described below.

#### TASK

Complete the `handleOrder()` method in `OrderConsumer.java`.

- Configure the handleOrder() method to receive messages from the orderChannel.
- Ensure that the method is automatically invoked when a message is sent through the channel.
- Extract the order ID from the message payload.
- Extract the customerName and amount values from the message headers.
- Display the extracted order details using the provided output statements.

Use the appropriate Spring Integration feature to connect the consumer to the `orderChannel` and use the `message` parameter received by `handleOrder()` to access the required information.

#### Expected Output

After completing the implementation and running the application, the processed message details should be displayed as:

```
===== MESSAGE CONSUMER OUTPUT =====
Order ID: ORD201
Customer Name: Rahul
Amount: 3500.0
Order processed successfully.
===================================

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:22:33.205Z  

```cpp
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



```

---

[View on CodeChef](https://www.codechef.com/problems/SPRINTLAB02)