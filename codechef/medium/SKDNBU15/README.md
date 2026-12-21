# SKDNBU15

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Fuel Consumption Tracker

Write a program to update the remaining fuel in a vehicle after a trip using the **subtraction assignment (`-=`)** operator. The program should deduct the fuel consumed from the initial fuel level and display the updated fuel level.

Take two float variables: fuelLevel = 45.5, fuelConsumed = 12.3

 **Expected Output:** 

```
33.2

```

## Solution

**Language:** Java  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T15:39:15.460Z  

```java
class Codechef {
    public static void main(String[] args) {
        
        float fuelLevel = 45.5f, fuelConsumed = 12.3f;
        
        // Subtract the fuel consumed using -=
        fuelLevel -= fuelConsumed;

        // Print the updated fuel level
        System.out.println(fuelLevel);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SKDNBU15)