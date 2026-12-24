import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxSubstring(String s) {
        int n = s.length();
        int left = 0, right = 0;
        Map<Character, Integer> mp = new HashMap<>();
        int maxSize = 0; // Initialize to 0 since length cannot be negative

        while (right < n) {
            char ch = s.charAt(right);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);

            while (mp.get(ch) > (ch - 'a' + 1)) {
                char leftChar = s.charAt(left);
                mp.put(leftChar, mp.get(leftChar) - 1);
                left++;
            }

            maxSize = Math.max(maxSize, right - left + 1);
            right++;
        }

        return maxSize;
    }
}