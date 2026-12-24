static int longestValidSubstring(String s) {
    int n = s.length();
    int[] count = new int[26];
    int left = 0, maxLen = 0;
    
    for (int right = 0; right < n; right++) {
        char c = s.charAt(right);
        count[c - 'a']++;
        
        while (count[c - 'a'] > (c - 'a' + 1)) {
            count[s.charAt(left) - 'a']--;
            left++;
        }
        
        maxLen = Math.max(maxLen, right - left + 1);
    }
    
    return maxLen;
}