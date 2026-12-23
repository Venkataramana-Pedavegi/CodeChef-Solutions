# FAOCU - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Anagram Occurrences

You are given two strings $S$ and $P$, consisting only of lowercase English letters.

A substring of $S$ is considered a match if it is an **anagram** of $P$. Two strings are anagrams if they contain the same characters with the same frequencies, possibly in a different order.

For example, `bca` and `abc` are anagrams.

Find all starting indices of substrings of $S$ that are anagrams of $P$.

The indices are **0-based**.

### Input Format
- The first line contains the string $S$ — the string in which anagram occurrences are to be searched.
- The second line contains the string $P$ — the pattern whose anagrams are to be found in $S$.
### Output Format

Print all valid starting indices in **increasing order**, separated by spaces.

If no such index exists, print `-1`.

### Constraints
- $1 \le |S| \le 10^5$
- $1 \le |P| \le |S|$
- $S$ and $P$ contain only lowercase English letters.
### Sample 1:
Input
Output
```
cbaebabacd
abc
```
```
0 6
```
### Explanation:

The substring starting at index $0$ is `cba`, which is an anagram of `abc`.

The substring starting at index $6$ is `bac`, which is also an anagram of `abc`.

Therefore, the required starting indices are `0 6`.

### Sample 2:
Input
Output
```
xyzzyxzyxzyxzyxyz
xyz
```
```
0 3 4 5 6 7 8 9 10 11 12 14
```
### Explanation:

Each listed index marks the beginning of a substring of length $3$ containing exactly one `x`, one `y`, and one `z`.

Therefore, all those substrings are anagrams of `xyz`.

## Solution

**Language:** Java  
**Runtime:** 0.10 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:34:25.475Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        String P = br.readLine();
        if (P == null) return;
        P = P.trim();
        
        int sLen = S.length();
        int pLen = P.length();
        
        if (sLen < pLen) {
            System.out.println(-1);
            return;
        }
        
        int[] pCount = new int[26];
        int[] sCount = new int[26];
        
        for (int i = 0; i < pLen; i++) {
            pCount[P.charAt(i) - 'a']++;
            sCount[S.charAt(i) - 'a']++;
        }
        
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (pCount[i] == sCount[i]) {
                matches++;
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        if (matches == 26) {
            result.add(0);
        }
        
        for (int i = pLen; i < sLen; i++) {
            int rCode = S.charAt(i) - 'a';
            int lCode = S.charAt(i - pLen) - 'a';
            
            sCount[rCode]++;
            if (sCount[rCode] == pCount[rCode]) {
                matches++;
            } else if (sCount[rCode] - 1 == pCount[rCode]) {
                matches--;
            }
            
            sCount[lCode]--;
            if (sCount[lCode] == pCount[lCode]) {
                matches++;
            } else if (sCount[lCode] + 1 == pCount[lCode]) {
                matches--;
            }
            
            if (matches == 26) {
                result.add(i - pLen + 1);
            }
        }
        
        if (result.isEmpty()) {
            System.out.println(-1);
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < result.size(); i++) {
                sb.append(result.get(i)).append(i == result.size() - 1 ? "" : " ");
            }
            System.out.println(sb.toString());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/FAOCU)