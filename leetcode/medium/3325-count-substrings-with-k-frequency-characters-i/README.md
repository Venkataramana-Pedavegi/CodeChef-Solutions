# Count Substrings With K-Frequency Characters I

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` and an integer `k`, return the total number of substrings of `s` where **at least one** character appears **at least** `k` times.

 

Original
Java
 **Example 1:** 

 **Input:** s = "abacb", k = 2

 **Output:** 4

 **Explanation:** 

The valid substrings are:

- `"aba"` (character `'a'` appears 2 times).
- `"abac"` (character `'a'` appears 2 times).
- `"abacb"` (character `'a'` appears 2 times).
- `"bacb"` (character `'b'` appears 2 times).

 **Example 2:** 

 **Input:** s = "abcde", k = 1

 **Output:** 15

 **Explanation:** 

All substrings are valid because every character appears at least once.

 

 **Constraints:** 

- `1 <= s.length <= 3000`
- `1 <= k <= s.length`
- `s` consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 43 MB (beats 74.26%)  
**Submitted:** 2026-12-19T15:47:16.167Z  

```java
class Solution {
    public int numberOfSubstrings(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            int c = s.charAt(right) - 'a';
            freq[c]++;

            while (freq[c] >= k) {
                count += n - right;
                freq[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/)