# SNAKEEAT - Rating 1940

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

### Snake Eating

The Chef has acquired a vicious bunch of snakes, and these snakes are ever hungry and end up eating each other. In particular, each snake i has a length  **Li**, whose initial value is given to you. A snake can eat any other snake which is not longer than itself. That is, snake i can eat snake j (i ≠ j), if  **Li**  ≥  **Lj**. And when a snake eats another snake, its length increases by 1. That is,  **Li**  increases by 1. A snake can eat multiple other snakes.

The Chef doesn't care about snakes eating each other. All he wants is to have as many snakes as possible, which are at least some particular lengths long. You are given  **Q**  values:  **K1, K2,.., KQ**. Treat each of them independently and output the answer for each. That is, for each  **Ki**, assume that you start out from the beginning with all the snakes alive and the lengths as the initial values given in the input, and find out the maximum number of snakes you can get whose length is at least  **Ki**.

### Input
- The first line contains an integer T, which is the number of testcases. The description of each testcase follows.
- The first line of each testcase contains two integers: N and Q, which denote the number of snakes initially, and the number of queries, respectively.
- The second line contains N space separated integers: L1, L2,.., LN, the initial lengths of the snakes.
- The i-th of the next Q lines contains a single integer, Ki.
### Output
- For each testcase, output Q lines, the i-th of which should have a single integer: The maximum number of snakes the Chef can get which are of length at least Ki.
### Constraints
- 1 ≤ T ≤ 5
- 1 ≤ N, Q ≤ 105
- 1 ≤ Li ≤ 109
- 1 ≤ Ki ≤ 109
### Explanation
### Sample 1:
Input
Output

```
2
5 2
21 9 5 8 10
10
15
5 1
1 2 3 4 5
100
```

```
3
1
0
```

### Explanation:

In the first testcase, first query, the second snake (length 9) can eat the fourth snake (length 8), and hence make its length 10. Now, there are four snakes left, and their lengths are {21, 10, 5, 10}. So, we have three snakes with length ? 10: Two snakes of length 10 and one snake of length 21. This is the best you can do.

In the second query, no matter what happens, you cannot get more than one snake of length ? 15.

In the second testcase, no matter what happens, you cannot get any snake of length ? 100. Hence the answer is 0.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T16:30:34.895Z  

```java
import java.util.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        
        String line = br.readLine();
        if (line == null) return;
        int T = Integer.parseInt(line.trim());
        
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            
            long[] L = new long[N];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                L[i] = Long.parseLong(st.nextToken());
            }
            
            Arrays.sort(L);
            
            // Prefix sums for O(1) range sum queries
            long[] pref = new long[N + 1];
            for (int i = 0; i < N; i++) {
                pref[i + 1] = pref[i] + L[i];
            }
            
            for (int q = 0; q < Q; q++) {
                long K = Long.parseLong(br.readLine().trim());
                
                // 1. Find the first snake with length >= K
                int idx = lowerBound(L, K);
                int alreadyValid = N - idx;
                
                // 2. Binary search for max 'm' snakes in [0, idx - 1] that can reach K
                int low = 0, high = idx, extraValid = 0;
                while (low <= high) {
                    int mid = low + (high - low) / 2;
                    long needed = (long) mid * K - (pref[idx] - pref[idx - mid]);
                    int availableToEat = idx - mid;
                    
                    if (availableToEat >= needed) {
                        extraValid = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }
                
                out.append(alreadyValid + extraValid).append("\n");
            }
        }
        System.out.print(out);
    }
    
    // Returns the first index where arr[index] >= target
    private static int lowerBound(long[] arr, long target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SNAKEEAT)