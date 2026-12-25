# DSAPROB16 - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Sort Array by Parity

You are given an array of integers. Your task is to sort the array such that all odd numbers come before all even numbers while maintaining the original relative order of the odd and even numbers.

### Input Format
- The first line contains an integer $N$ (the array size).
- The second line contains $N$ space-separated integers representing the elements of the array.
### Output Format

Output the sorted array where all odd numbers appear before all even numbers, maintaining the relative order.

### Constraints
- $1 \leq N \leq 10^5$
- $0 \leq a[i] \leq 10^9$
### Sample 1:
Input
Output
```
5
3 1 2 4 5
```
```
3 1 5 2 4
```
### Explanation:

In the given array, the odd numbers are 3,1 and 5, and the even numbers are 2 and 4. After sorting by parity while maintaining the original order, the result is 3,1,5,2,4.

### Sample 2:
Input
Output
```
6
2 4 6 1 3 5
```
```
1 3 5 2 4 6
```
### Explanation:

In the given array, the odd numbers are 1,3 and 5, and the even numbers are 2,4 and 6. After sorting by parity while maintaining the original order, the result is 1,3,5,2,4,6.

## Solution

**Language:** Java  
**Runtime:** 1.94 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T06:19:24.075Z  

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int even = 0;

        while (even < n) {
            while (even < n && arr[even] % 2 != 0) {
                even++;
            }

            if (even == n) {
                break;
            }
            int odd = even + 1;

            while (odd < n && arr[odd] % 2 == 0) {
                odd++;
            }

            if (odd == n) {
                break;
            }
            int temp = arr[odd];
            for (int j = odd; j > even; j--) {
                arr[j] = arr[j - 1];
            }

            arr[even] = temp;

            even++;
        }
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DSAPROB16)