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