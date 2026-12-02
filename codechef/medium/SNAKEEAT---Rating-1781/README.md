# SNAKEEAT - Rating 1781

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T16:29:46.960Z  

```java
import java.util.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        
        int T = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long H = Long.parseLong(st.nextToken());
            
            long[] A = new long[N];
            st = new StringTokenizer(br.readLine());
            long maxPile = 0;
            for (int i = 0; i < N; i++) {
                A[i] = Long.parseLong(st.nextToken());
                if (A[i] > maxPile) {
                    maxPile = A[i];
                }
            }
            
            long low = 1;
            long high = maxPile;
            long ans = maxPile;
            
            while (low <= high) {
                long mid = low + (high - low) / 2;
                if (canFinish(A, H, mid)) {
                    ans = mid;
                    high = mid - 1; // Try to find a smaller valid speed
                } else {
                    low = mid + 1;  // Need to eat faster
                }
            }
            
            out.append(ans).append("\n");
        }
        System.out.print(out);
    }
    
    private static boolean canFinish(long[] A, long H, long K) {
        long hours = 0;
        for (long pile : A) {
            hours += (pile + K - 1) / K;
            if (hours > H) return false; // Early exit
        }
        return hours <= H;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SNAKEEAT)