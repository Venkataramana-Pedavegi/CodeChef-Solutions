# FYISUJ40

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Astronaut Mission Data Tracker

Space agencies track astronaut missions, including mission codes, crew size, and total distance traveled. Use **`char`** for mission identifiers, **`short`** for crew size, and **`long`** for total space distance covered.

 **Expected Output:** 

```
Mission Code: A  
Crew Size: 7  
Distance Traveled: 3000000000 km  

```

Run the code, modify values, and explore different mission details!

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T17:19:09.895Z  

```java
class Codechef {
    public static void main(String[] args) {
        // Declare and assign mission details
        char missionCode = 'A';
        short crewSize = 7;
        long distanceTraveled = 3000000000L;

        // Print the mission data
        System.out.println("Mission Code: " + missionCode);
        System.out.println("Crew Size: " + crewSize);
        System.out.println("Distance Traveled: " + distanceTraveled + " km");
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/FYISUJ40)