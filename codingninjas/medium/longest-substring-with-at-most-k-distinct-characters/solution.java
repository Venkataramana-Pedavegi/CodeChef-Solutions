public class Solution {

    public static int kDistinctChars(int k, String str) {
        int n = str.length();
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            int rIdx = str.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            while (distinct > k) {
                int lIdx = str.charAt(left) - 'a';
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