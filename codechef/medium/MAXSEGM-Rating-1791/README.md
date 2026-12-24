# MAXSEGM - Rating 1791

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maximum Unique Segment

You are given 2 arrays **W** = (**W1**, **W2**,.., **WN**) and **C** = (**C1**, **C2**,.., **CN**) with **N** elements each. A range [l, r] is *unique* if all the elements **Cl**, **Cl+1**,.., **Cr** are unique (ie. no duplicates). The *sum* of the range is **Wl** +  **Wl+1** +... + **Wr**.

You want to find an *unique* range with the maximum *sum* possible, and output this sum.

### Input
- The first line of the input contains an integer **T**, denoting the number of test cases. The description of each testcase follows.
- The first line of each test case contains a single integer **N**, denoting the size of the arrays.
- The second line contains **N** space-separated integers : **C1**, **C2**,.., **CN**.
- The third line contains **N** space-separated integers : **W1**, **W2**,.., **WN**.
### Output

For each testcase, output a single integer in a new line, which should be the maximum possible *sum* of an *unique* range.

### Constraints
- **1** ≤  **T** ≤  **100** 
- **1** ≤  **N** ≤  **1000000** 
- **0** ≤  **Ci** <  **N** 
- **0** ≤  **Wi** ≤  **1000000000** 
- **1** ≤ Sum of **N** over all test cases ≤ **1000000** 
### Subtasks
- Subtask #1 (30 points): Sum of **N** over all test cases ≤ **10000** 
- Subtask #2 (70 points): Original constraints
### Sample 1:
Input
Output
```
1
5
0 1 2 0 2
5 6 7 8 2
```
```
21
```
### Explanation:

The range [2, 4] is an *unique* range because (1, 2, 0) has no duplicates. Its *sum* is 6 + 7 + 8 = 21. This is the maximum possible, and hence is the answer.

## Solution

**Language:** Java  
**Runtime:** 0.64 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:56:15.866Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            
            int[] C = new int[n];
            long[] W = new long[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                C[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                W[i] = Long.parseLong(st.nextToken());
            }

            boolean[] visited = new boolean[n];
            long maxSum = 0;
            long currentSum = 0;
            int l = 0;

            for (int r = 0; r < n; r++) {
                while (visited[C[r]]) {
                    visited[C[l]] = false;
                    currentSum -= W[l];
                    l++;
                }

                visited[C[r]] = true;
                currentSum += W[r];

                maxSum = Math.max(maxSum, currentSum);
            }

            out.append(maxSum).append("\n");
        }
        System.out.print(out);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAXSEGM)