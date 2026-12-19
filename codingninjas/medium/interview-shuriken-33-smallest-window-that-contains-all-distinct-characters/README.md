# Smallest window that contains all distinct characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Smallest window that contains all distinct characters
Moderate
0/80
4 upvotes
Asked in company
## Problem statement
Send feedback

This question was asked by Microsoft, Amazon and DailyHunt.

You are given a string. You have to find the smallest substring which contains all the distinct characters of the given string.

Follow Up: Try solving this question in O(n), using the sliding window technique.

Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
Time limit: 1 second

``` **Output format:** ```
The first and only line of output contains the smallest substring with all the distinct characters of given substring. If there are two or more substrings of same length, then print the one with smallest starting index.  

```
##### Sample Input:
```
aaab

```
##### Sample Output:
```
ab

```
##### Explanation:
```
ab of length 2 is the smallest window with highest number of distinct characters.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-19T15:31:05.002Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }
        String s = sc.next();
        int n = s.length();

        boolean[] visited = new boolean[256];
        int totalDistinct = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (!visited[c]) {
                visited[c] = true;
                totalDistinct++;
            }
        }

        int[] freq = new int[256];
        int left = 0;
        int count = 0;
        int minLen = n + 1;
        int startIdx = 0;

        for (int right = 0; right < n; right++) {
            char rightChar = s.charAt(right);
            freq[rightChar]++;
            if (freq[rightChar] == 1) {
                count++;
            }

            while (count == totalDistinct) {
                int windowLen = right - left + 1;
                if (windowLen < minLen) {
                    minLen = windowLen;
                    startIdx = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]--;
                if (freq[leftChar] == 0) {
                    count--;
                }
                left++;
            }
        }

        System.out.println(s.substring(startIdx, startIdx + minLen));
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/interview-shuriken-33-smallest-window-that-contains-all-distinct-characters_188409?leftPanelTabValue=SUBMISSION)