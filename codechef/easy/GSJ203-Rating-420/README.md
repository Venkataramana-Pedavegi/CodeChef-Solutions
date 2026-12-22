# GSJ203 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### How to accept integer inputs

We have already learned how to take user input in Learn Java course

### Task

Let us define a variable $N$ that accepts integer inputs. Output the same variable $N$.

Code the solution in the IDE and then click **Submit** to continue.

### Sample 1:
Input
Output
```
4312
```
```
4312
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T14:11:22.190Z  

```java
import java.util.Scanner;

class Codechef
{
	public static void main (String[] args)
	{
        Scanner objName = new Scanner(System.in);
        int N = objName.nextInt();
		System.out.println(N);
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GSJ203)