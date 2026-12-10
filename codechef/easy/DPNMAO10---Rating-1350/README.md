# DPNMAO10 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Longest Unique Substring

You are given a string $S$. Your task is to find the length of the longest substring that does not contain any repeating characters.

 **NOTE:**  A substring is a contiguous sequence of characters within a string.

### Input Format
- The first and only line of input contains a single string $S$. The string consists of lowercase English letters, digits and symbols.
### Output Format
- Print a single integer representing the length of the longest substring without repeating characters.
### Constraints
- $1 \leq |S| \leq 10^5$
### Sample 1:
Input
Output

```
pwwkew
```

```
3
```

### Explanation:

The longest substring without repeating characters is "wke", with a length of 3.
Note that "pwke" is a subsequence and not a substring.

### Sample 2:
Input
Output

```
abcabcbb
```

```
3
```

### Explanation:

The longest substring without repeating characters is "abc", which has a length of 3.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T15:51:18.870Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        
        String s = sc.nextLine();
        int n = s.length();
        
       
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);
        
        int maxLength = 0;
        int left = 0;
        
        for (int right = 0; right < n; right++) {
            char currentChar = s.charAt(right);
            
          
            if (lastIndex[currentChar] >= left) {
                left = lastIndex[currentChar] + 1;
            }
            
            
            lastIndex[currentChar] = right;
            
           
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        System.out.println(maxLength);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPNMAO10)