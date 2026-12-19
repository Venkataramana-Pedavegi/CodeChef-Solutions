# Longest Substring with At Most K Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Longest Substring with At Most K Distinct Characters
Moderate
0/80
Average time to solve is 20m
Contributed by
Prateek
182 upvotes
Asked in companies
## Problem statement
Send feedback

You are given a string 'str' and an integer ‘K’. Your task is to find the length of the largest substring with at most ‘K’ distinct characters.

 **For example:** ```
You are given ‘str’ = ‘abbbbbbc’ and ‘K’ = 2, then the substrings that can be formed are [‘abbbbbb’, ‘bbbbbbc’]. Hence the answer is 7.

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
1 <= T <= 10
1 <= K <= 26
1 <= |str| <= 10^6

The string str will contain only lowercase alphabets.    

Time Limit: 1 sec

``` **Note:** ```
You do not need to print anything. It has already been taken care of. Just implement the function.

```
##### Sample Input 1:
```
2
2
abbbbbbc
3
abcddefg

```
##### Sample Output 1:
```
7
4

```
##### Explanation:
```
For the first test case, ‘str’ = ‘abbbbbbc’ and ‘K’ = 2, then the substrings that can be formed are [‘abbbbbb’, ‘bbbbbbc’]. Hence the answer is 7.

For the second test case, ‘str’ = ‘abcddefg’ and ‘K’ = 3, then the substrings that can be formed is [‘cdde’, ‘ddef’]. Hence the answer is 4.

```
##### Sample Input 2:
```
2
3
aaaaaaaa
1
abcefg

```
##### Sample Output 2:
```
8   
1   

```

##### Hints:
```
1. Try to think of a brute force approach.
2. Try to think of a two-pointer solution.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-19T15:41:10.483Z  

```java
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
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/longest-substring-with-at-most-k-distinct-characters_2221410?leftPanelTabValue=SUBMISSION)