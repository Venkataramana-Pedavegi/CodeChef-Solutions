# DPNMAO22 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Fixed Vowel Permutations

You are given a string $S$ of uppercase English letters. Keeping all vowels ($A$, $E$, $I$, $O$, $U$) fixed, rearrange the consonants among the remaining positions.

Treat every consonant occurrence as distinct, even if some letters are the same. Find the number of possible arrangements.

### Input Format
- A single line containing the string $S$.
### Output Format
- Print a single integer: the number of possible arrangements.
### Constraints
- $1 \leq |S| \leq 12$
- $S$ contains only uppercase English letters.
### Sample 1:
Input
Output
```
ABC
```
```
2
```
### Explanation:

The vowel $A$ stays in its position. The valid arrangements are:

- `ABC`
- `ACB`
### Sample 2:
Input
Output
```
AEIOU
```
```
1
```
### Explanation:

There are no consonants to rearrange, so there is exactly $1$ arrangement.

### Sample 3:
Input
Output
```
BANANA
```
```
6
```
### Explanation:

All three occurrences of $A$ stay in their positions. To tell the two occurrences of $N$ apart, they are labelled `N1` and `N2`. The numbers are only labels and are not part of the string.

The valid arrangements are:

- `B A N1 A N2 A`
- `B A N2 A N1 A`
- `N1 A B A N2 A`
- `N1 A N2 A B A`
- `N2 A B A N1 A`
- `N2 A N1 A B A`

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T17:00:41.801Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isVowel(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int consonantCount = 0;
        
        for (char ch : s.toCharArray()) {
            if (!isVowel(ch)) {
                consonantCount++;
            }
        }
        System.out.println(factorial(consonantCount));
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPNMAO22)