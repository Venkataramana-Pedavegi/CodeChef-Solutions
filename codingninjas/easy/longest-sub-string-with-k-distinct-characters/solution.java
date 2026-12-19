import java.util.*;
import java.io.*;

public class Solution {
    public static int getLengthofLongestSubstring(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            int rIdx = s.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            while (distinct > k) {
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}