# Smallest Window

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Smallest Window
Moderate
0/80
Average time to solve is 10m
Contributed by
Arindam
37 upvotes
Asked in companies
## Problem statement
Send feedback

You are given two strings S and X containing random characters. Your task is to find the smallest substring in S which contains all the characters present in X.

Example:

```
Let S = “abdd” and X = “bd”.

The windows in S which contain all the characters in X are: 'abdd', 'abd', 'bdd', 'bd'. 
Out of these, the smallest substring in S which contains all the characters present in X is 'bd'. 
All the other substring have a length larger than 'bd'.

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
1 <= T <= 10 
1 <= |S|, |X| <= 10^5

Here, |S| denotes the length of string S and |X| denotes the length of string X.
Time Limit: 1 sec

```
##### Sample Input 1:
```
2
cn
c
kmmdnj
mj

```
##### Sample Output 1:
```
c
mdnj

```
##### Explanation 1:
```
For the first test case when S = 'cn' and X = 'c'. 
The substrings in S which contain all the characters present in X are: 'cn' and 'n'. Out of these, the smallest substring is 'c'.

For the second test case when S = 'kmmdnj' and X = 'mj'. 
The substrings in S which contain all the characters present in X are: 'kmmdnj', 'mmdnj', 'mdnj'. Out of these, the smallest substring is 'mdnj'.

```
##### Sample Input 2:
```
3
ilovecodingninjas
oiln
aabaac
aba
AbbaBxA
BA

```
##### Sample Output 2:
```
lovecodin
aab
BxA

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-19T15:29:30.773Z  

```java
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
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/smallest-window-in-string-containing-all-the-characters-of-another-string_981175?leftPanelTabValue=SUBMISSION)