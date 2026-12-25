# DSCPPAS277 - Rating 1150

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Flipping subarray
-

You are given a binary array $arr$ whose elements are only $0$ and $1$. Your task is to find the length of the longest subarray that contains only $1s$ after flipping exactly one contiguous subarray from $0$ to $1$.

-

You must perform the flip operation at least once.

### Input Format
- The first line contains one integer $n$, the size of the array. - Next line contains $n$ integers $arr[0],arr[1]...arr[n]$, representing the elements of the array.
### Output Format
- Find length of longest subarray with $1$ after flipping one contiguous subarray.
### Constraints
- $1 \leq n \leq 10^5$
- $0 \leq arr[i] \leq 1$
### Sample 1:
Input
Output
```
3
0 1 0

```
```
2
```
### Explanation:

Flip the first contiguous 0 to make it 1, the arr would look like 1,1,0. it contains 2 ones that are maximum from all possible cases.

### Sample 2:
Input
Output
```
3
0 0 0

```
```
3
```
### Explanation:

FLip all the elements as it is contiguous, then the arr would look like 1,1,1 and it has a maximum number of ones that is 3.

## Solution

**Language:** Java  
**Runtime:** 0.36 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T06:07:14.818Z  

```java
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean hasZero = false;
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] == 0) {
                hasZero = true;
            }
        }
        
        if (!hasZero) {
            System.out.println(n - 1);
            sc.close();
            return;
        }
        
        int maxLen = 0;
        int prevOnes = 0;
        int currZeros = 0;
        int currOnes = 0;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                currOnes++;
            } else {
                if (i > 0 && arr[i - 1] == 1) {
                    prevOnes = currOnes;
                    currOnes = 0;
                    currZeros = 1;
                } else {
                    currZeros++;
                }
            }
            maxLen = Math.max(maxLen, prevOnes + currZeros + currOnes);
        }
        
        System.out.println(maxLen);
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DSCPPAS277)