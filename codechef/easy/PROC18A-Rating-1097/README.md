# PROC18A - Rating 1097

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### The Great Run

Vishal loves running. He often visits his favourite Nehru Park and runs for very long distances. On one such visit he found that the number of girls in the park was unusually high. Now he wants to use this as an opportunity to impress a large number of girls with his awesome speed.

The track on which he runs is an $\text{N}$ kilometres long straight path. There are $\mathbf{a_i}$ girls standing within the $\text{ith}$ kilometre of this path. A girl will be impressed only if Vishal is running at his maximum speed when he passes by her. But he can run at his best speed only for a single continuous stretch of $\text{K}$ kilometres. Now Vishal wants to know what is the maximum number of girls that he can impress.

### Input

First line of the input contains the number of testcases $\text{T}$.

For each test case,

First line contains two space-separated integers $\text{N}$ and $\text{K}$, the length of the track and the maximum distance he can run at his best speed.

Second line contains N space-separated integers, the number of girls within each kilometre of the track.

### Output

For each test case print one line containing an integer, denoting the maximum number of girls Vishal can impress.

### Constraints

$1 \leq \text{T} \leq 10$

$1 \leq \text{K} \leq \text{N} \leq 100$

$1 \leq \mathbf{a_i} \leq 100$

### Sample 1:
Input
Output
```
1
7 2
2 4 8 1 2 1 8
```
```
12
```
### Explanation:

He can impress 4+8=12 girls if he runs at his best speed between the 2nd and the 3rd kilometre, inclusive.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:28:51.544Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.IOException;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            int[] arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int sum = 0;

            // Sum of the first K elements (First Window)
            for (int i = 0; i < K; i++) {
                sum += arr[i];
            }

            int max = sum;

            // Sliding Window Technique
            for (int i = K; i < N; i++) {
                // Add the new element entering the window from the right
                sum += arr[i];
                // Remove the old element leaving the window from the left
                sum -= arr[i - K];

                if (sum > max) {
                    max = sum;
                }
            }

            System.out.println(max);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PROC18A)