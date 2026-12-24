# MINSIM - Rating 1475

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Minimum Similar Substring

Given two strings $s$,$t$, Alice calls a string $t$ similar to string $s$ if all the characters(including duplicates) present in the string $t$ are present in string $s$.

Find the shortest substring of the string $s$ which is similar to $t$ to make Alice happy. If there is no such substring, print “IMPOSSIBLE” without the quotes.

String $a$ is a substring of string $b$ if it is possible to choose several consecutive letters in $b$ in such a way that they form $a$.

### Input Format
- The first line will contain 2 integers $|S|,|T|$
- The second line contains the string $S$.
- The third line contains the string $T$.
### Output Format

Output the length of the shortest similar substring and the substring as well on different lines. If multiple answers are possible then output the earliest substring of the string $s$. If there is no such substring, print “IMPOSSIBLE” without the quotes.

### Constraints
- $1 \leq |S|,|T| \leq 10^5$
### Subtasks
- 30 points : $1 \leq |S|,|T| \leq 10^3$
- 70 points : $1 \leq |S|,|T| \leq 10^5$
### Sample 1:
Input
Output
```
8 2
aabcbcde
ad

```
```
6
abcbcd

```
### Explanation:

Substrings {abcbcde,abcbcd} follow the similar substring condition out of which abcbcd is the shortest.

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:58:00.765Z  

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int sLength = scanner.nextInt();
        int tLength = scanner.nextInt();
        scanner.nextLine();
        String s = scanner.nextLine();
        String t = scanner.nextLine();
        
        int[] freq = new int[26];
        for (char c : t.toCharArray()) {
            freq[c - 'a']++;
        }
        
        int left = 0, count = 0, minLength = Integer.MAX_VALUE, start = -1;
        int[] window = new int[26];
        
        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'a';
            window[index]++;
            
            if (window[index] <= freq[index]) {
                count++;
            }
            
            while (count == t.length()) {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }
                
                int leftIndex = s.charAt(left) - 'a';
                window[leftIndex]--;
                
                if (window[leftIndex] < freq[leftIndex]) {
                    count--;
                }
                
                left++;
            }
        }
        
        if (start == -1) {
            System.out.println("IMPOSSIBLE");
        } else {
            System.out.println(minLength);
            System.out.println(s.substring(start, start + minLength));
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MINSIM)