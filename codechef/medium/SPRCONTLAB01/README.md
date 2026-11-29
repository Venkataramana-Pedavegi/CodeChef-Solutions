# SPRCONTLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Configure and Use the Spring Container

Create a Spring application that uses the  **Spring IoC Container**  to create and manage application objects.

Complete the following tasks:

- In AppConfig.java: Configure the class as a Spring configuration class. Define a Spring bean for MessageService. Define a Spring bean for NotificationService. Make Spring inject the MessageService bean into NotificationService.
- In Main.java: Create a Spring ApplicationContext using AppConfig. Retrieve NotificationService from the container. Call sendNotification() and print the returned value. Close the Spring context after use.

Do not manually create `NotificationService` inside `Main.java`.

### Expected Output

```
Notification: Spring Container Ready

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:00:48.515Z  

```cpp
BeanFactory is the basic Spring IoC container that provides bean creation, dependency injection, and lifecycle management.

ApplicationContext builds on BeanFactory and provides additional functionality such as event handling, internationalization, resource loading, annotation processing, and automatic bean post-processing.

Therefore, ApplicationContext is generally used in modern Spring applications, while BeanFactory represents the basic container functionality.
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRCONTLAB01)