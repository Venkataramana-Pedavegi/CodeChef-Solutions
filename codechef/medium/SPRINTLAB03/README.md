# SPRINTLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lab - Send and Receive Messages Using Spring JMS

In Spring JMS, a message producer sends messages to a JMS destination, while a message consumer receives and processes them. In this lab, you will implement a producer and consumer to send and receive an order message through a JMS queue.

 **Project Files** 
The project contains the following important files:

- OrderProducer.java - You will implement the logic to send an order message to the JMS queue.
- OrderConsumer.java - You will configure the consumer to receive and process messages from the JMS queue.
- JmsDemo.java - Sends a sample order and verifies that it was processed successfully.
- DemoApplication.java - Starts the Spring Boot application.
- application.properties - Configures the embedded JMS broker used by this project.

 **Note:**  Do not modify the other files. Your task is only to complete `OrderProducer.java` and `OrderConsumer.java`. Do not rename the classes or change the existing method names, parameters, or return types.

#### TASK

Complete the implementation of `OrderProducer.java` and `OrderConsumer.java`.
 **1. Implement `OrderProducer.java`** 
Complete the `OrderProducer` class to send an order message through the JMS queue.
You need to:

- Declare a JmsTemplate field and inject it through the constructor - add the corresponding import (org.springframework.jms.core.JmsTemplate).
- Use the provided order parameter as the message content.
- Send the order message to the order.queue destination.

 **2. Implement `OrderConsumer.java`** 
Complete the `OrderConsumer` class to receive and process messages from the JMS queue.
You need to:

- Configure receiveOrder() to receive messages from the order.queue destination, using Spring JMS's @JmsListener(destination = "order.queue") annotation above the method - add the corresponding import (org.springframework.jms.annotation.JmsListener).
- Store the received order in the lastOrder variable.
- Display the received order using the provided output statement.

Use the appropriate Spring JMS features to connect the producer and consumer to the `order.queue`.

#### Expected Output

After completing the implementation and running the application, the order should be sent and processed successfully:

```
===== SPRING JMS DEMO =====
Sending: Order #101: Laptop
Received order: Order #101: Laptop
Message processed successfully.
===========================

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:24:38.614Z  

```cpp
package com.example.demo;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final JmsTemplate jmsTemplate;

    public OrderProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendOrder(String order) {
        jmsTemplate.convertAndSend("order.queue", order);
    }
}



```

---

[View on CodeChef](https://www.codechef.com/problems/SPRINTLAB03)