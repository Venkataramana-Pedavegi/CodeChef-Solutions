# RAINBOWA - Rating 1467

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Chef and Rainbow Array

Chef likes all arrays equally. But he likes some arrays more equally than others. In particular, he loves Rainbow Arrays.

An array is Rainbow if it has the following structure:

- First **a1** elements equal **1**.
- Next **a2** elements equal **2**.
- Next **a3** elements equal **3**.
- Next **a4** elements equal **4**.
- Next **a5** elements equal **5**.
- Next **a6** elements equal **6**.
- Next **a7** elements equal **7**.
- Next **a6** elements equal **6**.
- Next **a5** elements equal **5**.
- Next **a4** elements equal **4**.
- Next **a3** elements equal **3**.
- Next **a2** elements equal **2**.
- Next **a1** elements equal **1**.
- **ai** can be any non-zero positive integer.
- There are no other elements in array.

Help Chef in finding out if the given array is a Rainbow Array or not.

### Input
- The first line of the input contains an integer **T** denoting the number of test cases.
- The first line of each test case contains an integer **N**, denoting the number of elements in the given array.
- The second line contains **N** space-separated integers **A1**, **A2**,..., **AN** denoting the elements of array.
### Output
- For each test case, output a line containing "yes" or "no" (without quotes) corresponding to the case if the array is rainbow array or not.
### Constraints
- 1 ≤ **T** ≤ 100
- 7 ≤ **N** ≤ 100
- 1 ≤ **Ai** ≤ 10
### Subtasks
- **Subtask 1** (100 points) : Original constraints
### Sample 1:
Input
Output
```
3
19
1 2 3 4 4 5 6 6 6 7 6 6 6 5 4 4 3 2 1
14
1 2 3 4 5 6 7 6 5 4 3 2 1 1
13
1 2 3 4 5 6 8 6 5 4 3 2 1
```
```
yes
no
no
```
### Explanation:

The first example satisfies all the conditions.

The second example has **1** element of value **1** at the beginning and **2** elements of value **1** at the end.

The third one has no elements with value **7** after elements with value **6**.

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T06:08:37.189Z  

```java
import java.util.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            
            int left = 0;
            int right = n - 1;
            boolean isRainbow = true;
            
            // Check numbers 1 through 6 symmetrically
            for (int num = 1; num <= 6; num++) {
                int countLeft = 0;
                while (left <= right && arr[left] == num) {
                    countLeft++;
                    left++;
                }
                
                int countRight = 0;
                while (left <= right && arr[right] == num) {
                    countRight++;
                    right--;
                }
                
                // Must appear at least once and match on both sides
                if (countLeft == 0 || countLeft != countRight) {
                    isRainbow = false;
                    break;
                }
            }
            
            // Remaining middle elements must exist and all be 7
            if (isRainbow) {
                if (left > right) {
                    isRainbow = false;
                } else {
                    while (left <= right) {
                        if (arr[left] != 7) {
                            isRainbow = false;
                            break;
                        }
                        left++;
                    }
                }
            }
            
            System.out.println(isRainbow ? "yes" : "no");
        }
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/RAINBOWA)