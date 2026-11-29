# SPRINTLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Create and Send a Spring Message

In Spring Integration, a `Message` carries a payload along with additional information called headers. In this lab, you will create an order message, add relevant headers, and send it through a `MessageChannel`.

 **Project Files** 
The project contains the following important files:

- OrderProducer.java - You will implement the message creation and sending logic in this file.
- IntegrationConfig.java - Configures the orderChannel used to send messages.
- MessageProducerDemo.java - Demonstrates the message producer and displays the message details.
- DemoApplication.java - Starts the Spring Boot application.

 **Note:**  Do not modify the other files. Your task is only to complete the body of `sendOrder()` inside `OrderProducer.java` - do not rename the class or change the method's name, parameters, or return type.

#### TASK

Complete the `sendOrder()` method in `OrderProducer.java`. Inside this method:

- Create an order message using the provided order details.
- Use the orderId as the message payload.
- Include the following information as message headers: eventType with the value ORDER_CREATED customerName with the provided customer name amount with the provided order amount
- Send the message through the provided orderChannel.

Use the provided parameters of the `sendOrder()` method to set the payload and headers.

#### Expected Output

After completing the implementation and running the application, the message details should be displayed as:

```
===== MESSAGE PRODUCER OUTPUT =====
Payload: ORD101
Event Type: ORDER_CREATED
Customer Name: Alice
Amount: 2500.0
===================================

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:21:57.853Z  

```cpp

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



```

---

[View on CodeChef](https://www.codechef.com/problems/SPRINTLAB01)