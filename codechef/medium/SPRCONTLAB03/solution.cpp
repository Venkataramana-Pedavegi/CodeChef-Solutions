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