public class Solution {
    public static int countSubStrings(String str, int k) {
        return countAtMostK(str, k) - countAtMostK(str, k - 1);
    }

    private static int countAtMostK(String str, int k) {
        if (k == 0) {
            return 0;
        }

        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int count = 0;

        for (int right = 0; right < str.length(); right++) {
            int rIdx = str.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            // Shrink window until it has at most k distinct characters
            while (distinct > k) {
                int lIdx = str.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            // All substrings ending at 'right' and starting between 'left' and 'right' are valid
            count += (right - left + 1);
        }

        return count;
    }
}