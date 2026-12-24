# SLDW0105 - Rating 1050

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Finding the Subarray with Minimum Sum of Size K

You are given an array of integers and you need to find a subarray of size $K$ that has the minimum sum in all the subarray of size $K$.

### Input Format
- The first line contains two integers $N$ and $K$, representing the size of the array and the size of the subarray, respectively.
- The second line contains $N$ space-separated integers representing the elements of the array.
### Output Format

Output a single integer representing the minimum sum of a subarray of size $K$.

### Constraints
- $1 \leq N \leq 10^5$
- $1 \leq K \leq N$
- $0 \leq |A[i]| \leq 10^9$
### Sample 1:
Input
Output
```
10 3
1 2 3 4 5 6 7 8 9 10
```
```
6
```
### Explanation:

The subarray with the minimum sum of size 3 is [1, 2, 3], and the sum is 6.

### Sample 2:
Input
Output
```
5 2
4 3 2 1 5
```
```
3
```
### Explanation:

The subarray with the minimum sum of size 2 is [1, 2], and the sum is 3.

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:31:17.016Z  

```java
import java.util.Scanner;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        long current_sum = 0;
        
        // Calculate the sum of the first window of size k
        for (int i = 0; i < k; i++) {
            current_sum += arr[i];
        }
        long min_sum = current_sum;

        // Slide the window across the rest of the array
        for (int i = k; i < n; i++) {
            // Add the new element and remove the first element of the previous window
            current_sum += arr[i] - arr[i - k];
            if (current_sum < min_sum) {
                min_sum = current_sum;
            }
        }
        return min_sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        System.out.println(findMinSumSubarray(n, k, arr));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SLDW0105)