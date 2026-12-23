# SREFOR

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### String Reformatting

You are given a string $S$ and an integer $K$.

The string may contain uppercase letters, lowercase letters, digits, and dashes (`-`). In the reformatted string, all letters must be uppercase and the original dashes are ignored.

The remaining letters and digits must appear in their original order and be divided into groups separated by dashes. Every group must contain exactly $K$ characters, except the first group, which may contain fewer than $K$ characters.

For example, if $S=$ `2-5g-3-J` and $K=2$, the reformatted string is `2-5G-3J`.

Print the **reformatted string**.

### Input Format
- The first line contains the string $S$.
- The second line contains an integer $K$.
### Output Format
- Print the reformatted string.
### Constraints
- $1 \le |S| \le 100$
- $1 \le K \le 100$
- $S$ contains only uppercase English letters, lowercase English letters, digits, and dashes (`-`).
- $S$ contains at least one alphanumeric character.
### Sample 1:
Input
Output
```
5F3Z-2e-9-w
4
```
```
5F3Z-2E9W
```
### Explanation:

After removing the dashes and converting lowercase letters to uppercase, the string becomes `5F3Z2E9W`.

Grouping the characters in groups of $4$ gives:

`5F3Z-2E9W`

### Sample 2:
Input
Output
```
2-5g-3-J
2
```
```
2-5G-3J
```
### Explanation:

After removing the dashes and converting lowercase letters to uppercase, the string becomes `25G3J`.

Grouping from the end in groups of $2$ gives:

`2-5G-3J`

The first group contains only one character, which is allowed.

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T08:38:24.311Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        
        String KStr = br.readLine();
        if (KStr == null) return;
        int K = Integer.parseInt(KStr.trim());
        
        // Remove dashes and convert to uppercase
        StringBuilder cleanStr = new StringBuilder();
        for (int i = 0; i < S.length(); i++) {
            char c = S.charAt(i);
            if (c != '-') {
                cleanStr.append(Character.toUpperCase(c));
            }
        }
        
        int len = cleanStr.length();
        if (len == 0) return;
        
        int firstGroupSize = len % K;
        if (firstGroupSize == 0) {
            firstGroupSize = K;
        }
        
        StringBuilder result = new StringBuilder();
        result.append(cleanStr.substring(0, firstGroupSize));
        for (int i = firstGroupSize; i < len; i += K) {
            result.append("-").append(cleanStr.substring(i, i + K));
        }
        
        System.out.println(result.toString());
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SREFOR)