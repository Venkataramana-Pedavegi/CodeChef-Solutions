import java.util.HashMap;
import java.util.Map;

class Solution {
    public int longestUniqueSubstring(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0;
        int longest = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            while (freq.get(ch) > 1) {
                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                left++;
            }

            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }
}