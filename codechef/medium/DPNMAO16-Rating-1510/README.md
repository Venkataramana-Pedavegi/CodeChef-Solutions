# DPNMAO16 - Rating 1510

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maximum Product Pair

You are given an array $A$ of integers and a target value $T$. Your task is to find a pair of distinct elements in the array that sum up to the target value. Among all such valid pairs, you must identify the one that has the maximum product.

### Input Format
- The first line contains two space separated integers, $N$ denoting the size of the array and the target $T$.
- The second line contains $N$ space separated integers, representing the elements of the array.
### Output Format
- Print the two numbers of the pair with the maximum product, separated by a space. The larger number must be printed first.
- If no pair sums up to the target, print $-1$.
### Constraints
- $1 \leq N \leq 10^5$
- $1 \leq A_i \leq 10^9$
- $1 \leq T \leq 2 * 10^9$
### Sample 1:
Input
Output
```
8 18
11 1 2 8 10 11 15 7
```
```
10 8
```
### Explanation:

The pairs that sum to 18 are (11, 7) and (10, 8). Product of (11, 7) is 77. Product of (10, 8) is 80. The maximum product is 80, so the output is 10 8.

## Solution

**Language:** Java  
**Runtime:** 0.10 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:59:24.123Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int target = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long maxProd = -1;
        int res1 = -1, res2 = -1;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    long currentProd = (long)arr[i] * arr[j];
                    if (!found || currentProd > maxProd) {
                        maxProd = currentProd;
                        res1 = arr[i];
                        res2 = arr[j];
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println(-1);
        } else {
            if (res1 > res2) {
                System.out.println(res1 + " " + res2);
            } else {
                System.out.println(res2 + " " + res1);
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPNMAO16)