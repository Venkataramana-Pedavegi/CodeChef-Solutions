import java.util.*;
import java.io.*;

public class Solution {
    public static String smallestWindow(String s, String x) {
        int n = s.length();
        int m = x.length();

        if (m > n) {
            return "";
        }

        int[] need = new int[256];
        for (int i = 0; i < m; i++) {
            need[x.charAt(i)]++;
        }

        int left = 0, right = 0;
        int required = m;
        int minLen = Integer.MAX_VALUE;
        int startIndex = -1;

        while (right < n) {
            char rightChar = s.charAt(right);
            if (need[rightChar] > 0) {
                required--;
            }
            need[rightChar]--;
            right++;

            while (required == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);
                need[leftChar]++;
                if (need[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return startIndex == -1 ? "" : s.substring(startIndex, startIndex + minLen);
    }
}