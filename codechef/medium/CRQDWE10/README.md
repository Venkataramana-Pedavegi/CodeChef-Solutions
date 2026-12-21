# CRQDWE10

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Track Poster Stock

Managing inventory is essential for tracking stock levels. In this task, you will explore how Java can update and track poster stock using arithmetic operations.

 **Steps to Complete** 

- Subtract `removedPosters` from `totalPosters` to account for damaged and sold posters.
- Add `newPosters` to update the stock.
- Print `updatedStock` to display the final count.

 **Expected Output** 

```
165  

```

Write the code and click the "Run" button to check your results.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T15:30:40.434Z  

```java
class Codechef {
    public static void main(String[] args) {
        // Declare integer variables for poster inventory
        int totalPosters = 200, removedPosters = 75, newPosters = 40;
        
        // Calculate the updated stock
        int updatedStock = totalPosters - removedPosters + newPosters;



        // Print the updated stock
        System.out.println(updatedStock);

    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CRQDWE10)