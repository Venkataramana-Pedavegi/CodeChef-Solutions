# SPRCONTLAB03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Spring Bean Configuration Approaches

A notification application must be configured using three Spring bean-configuration approaches:  **XML configuration, Java configuration, and annotation-based configuration**.

Complete only the following files:

- src/main/resources/applicationContext.xml Define an EmailService bean. Define a NotificationService bean with the bean ID xmlNotificationService. Inject the EmailService bean into NotificationService through its constructor.
- src/main/java/com/springconfig/javaconfig/JavaConfig.java Mark the class as a Spring Java configuration class. Create a bean for EmailService. Create a bean for NotificationService and inject the MessageService dependency.
- src/main/java/com/springconfig/annotation/AnnotationConfig.java Mark the class as a Spring configuration class. Enable component scanning for com.springconfig.annotation.
- src/main/java/com/springconfig/annotation/SmsService.java Make SmsService discoverable through component scanning.
- src/main/java/com/springconfig/annotation/AnnotatedNotificationService.java Make the class a Spring-managed service. Configure Spring to autowire MessageService through the parameterized constructor.

Do not modify any other source file or `pom.xml`.

 **Expected Output** 

After completing the task:

- XML configuration must produce Email: Hello from Spring!.
- Java configuration must produce Email: Hello from Spring!.
- Annotation configuration must produce SMS: Hello from Spring!.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T15:04:47.434Z  

```cpp
<?xml version="1.0" encoding="UTF-8"?>

<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="
       http://www.springframework.org/schema/beans
       https://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- Completed: Define an EmailService bean -->
    <bean id="emailService"
          class="com.springconfig.common.EmailService"/>

    <!-- Completed: Define NotificationService and inject EmailService -->
    <bean id="xmlNotificationService"
          class="com.springconfig.common.NotificationService">
        <constructor-arg ref="emailService"/>
    </bean>

</beans>
```

---

[View on CodeChef](https://www.codechef.com/problems/SPRCONTLAB03)