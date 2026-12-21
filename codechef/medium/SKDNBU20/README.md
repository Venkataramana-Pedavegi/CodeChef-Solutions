# SKDNBU20

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Salary Bonus Calculator

Write a program to update an employee's salary after applying a bonus multiplier using the **multiplication assignment (`*=`)** operator. The program should multiply the current salary by the bonus factor and display the new salary.

```
salary = 45000.75, bonusMultiplier = 1.10

```

 **Expected Output:** If stored and printed correctly, your output should look something like:

```
49500.825

```

## Solution

**Language:** Java  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T15:40:21.652Z  

```java
class Codechef {
    public static void main(String[] args) {
        // Given variables: Initial salary and bonus multiplier
        double salary = 45000.75, bonusMultiplier = 1.10;

        // Multiply salary by the bonus multiplier using *=
        salary *= bonusMultiplier;

        // Print the updated salary
        System.out.println(salary);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SKDNBU20)