# PTREM

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Pattern Removal

You are given two alphanumeric strings $S$ and $P$.

Whenever $P$ appears in $S$, the **leftmost occurrence of $P$ is removed from $S$**. After each removal, the remaining parts of $S$ join together, which may create a new occurrence of $P$.

For example, if $S=$ `AbAAbcbcc` and $P=$ `Abc`, the string changes as follows:

`AbAAbcbcc` $\rightarrow$ `AbAbcc` $\rightarrow$ `Abc` $\rightarrow$ ""

The matching is **case-sensitive**, so uppercase and lowercase letters are considered different.

Find the **final string $S$** after all possible occurrences of $P$ have been removed. If no characters remain, print `Defeat`.

### Input Format
- The first line contains the string $S$.
- The second line contains the pattern $P$.
### Output Format

Print the string remaining after all possible removals.

If the entire string is removed, print `Defeat`.

### Constraints
- $1 \le |S| \le 100$
- $1 \le |P| \le 100$
- $S$ and $P$ contain only uppercase English letters, lowercase English letters, and digits.
### Sample 1:
Input
Output
```
xAbcyAAbcbAbccz
Abc
```
```
xyz
```
### Explanation:

The pattern is repeatedly removed from the leftmost possible position:

`xAbcyAAbcbAbccz` $\rightarrow$ `xyAAbcbAbccz` $\rightarrow$ `xyAbAbccz` $\rightarrow$ `xyAbcz` $\rightarrow$ `xyz`

No occurrence of `Abc` remains.

Therefore, the final string is `xyz`.

### Sample 2:
Input
Output
```
AbAAbcbcc
Abc
```
```
Defeat
```
### Explanation:

The pattern `Abc` is removed repeatedly from the string:

`AbAAbcbcc` $\rightarrow$ `AbAbcc` $\rightarrow$ `Abc` $\rightarrow$ ""

After the final removal, no characters remain.

Therefore, the output is `Defeat`.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T07:06:01.843Z  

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
        String P = br.readLine();
        if (P == null) return;
        P = P.trim();
        
        int sLen = S.length();
        int pLen = P.length();
        
        if (pLen > sLen) {
            System.out.println(S);
            return;
        }
        
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < sLen; i++) {
            stack.append(S.charAt(i));
            if (stack.length() >= pLen) {
                boolean match = true;
                int start = stack.length() - pLen;
                for (int j = 0; j < pLen; j++) {
                    if (stack.charAt(start + j) != P.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    stack.setLength(start);
                }
            }
        }
        
        if (stack.length() == 0) {
            System.out.println("Defeat");
        } else {
            System.out.println(stack.toString());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PTREM)