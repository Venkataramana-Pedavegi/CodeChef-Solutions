# SLDW0104 - Rating 1250

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Special Substring

Chef gave you a string $S$ of size $N$ which contains only lowercase English letters and asked you to find the length of the longest substring of the string which satisfies the following condition:

- Each character $\beta$ should appear at most $f(\beta)$ times.

Here $f(\beta)$ denotes the index of the character $\beta$ in the alphabet series. For example $f('a')$ = $1$, $f('b')$ = $2$ and so on.

 **Note:** A substring of a string is a contiguous subsequence of that string.

### Input Format
- First-line will contain $T$ - the number of test cases. Then the test cases follow.
- Each test case contains two lines of input.
- The first line of every test case contains an integer $N$ - the size of the string.
- The second line of every test case contains a string $S$ of size $N$.
### Output Format

For each testcase, output in a single line - the answer to the $i$-th test case.

### Constraints
- $1 \leq T \leq 2500$
- $1 \leq N \leq 10^5, \sum N \leq 5\cdot10^5$
- The string contains only lowercase english letters
### Subtasks
- **Subtask #1:** 10 points : $1 \leq N \leq 10^2, \sum N \leq 5\cdot10^2$
- **Subtask #2:** 20 points : $1 \leq N \leq 10^3, \sum N \leq 5\cdot10^3$
- **Subtask #3:** 70 points : $1 \leq N \leq 10^5, \sum N \leq 5\cdot10^5$
### Sample 1:
Input
Output
```
2
6
jyjerm
4
abbb
```
```
6
3
```
### Explanation:
-

 **Test Case $1$** : Every character appears less than its index in the English alphabet so we can consider the entire string.

-

 **Test Case $2$** : We can consider 'b' at most 2 times, therefore, the answer is $3$.

## Solution

**Language:** Java  
**Runtime:** 0.35 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:39:46.894Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/SLDW0104)