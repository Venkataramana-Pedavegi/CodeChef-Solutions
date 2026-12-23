# DPNMAO14 - Rating 1300

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Alice Favourite Playlist

Alice has a collection of songs represented as a string $S$, where each character is a song. A playlist is a contiguous substring of $S$ with exactly $K$ songs. Alice's favourite song is $a$. She wants to create a playlist that contains the maximum possible number of her favourite song.

Your task is to find and return an integer representing the maximum number of $a$'s she can have in a single playlist of size $K$.

### Input Format
- The first line contains a string $S$.
- The second line contains an integer $K$.
### Output Format
- Print a single integer representing the maximum number of $a$'s in any substring of $S$ of length $K$.
### Constraints
- $1 \leq |S|, |K| \leq 10^5$
### Sample 1:
Input
Output
```
acdbaaca
3
```
```
2
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:59:01.855Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();

        int max_a = 0, current_a = 0;

        if (s.length() < k) {
            System.out.println(0);
            return;
        }

        for (int i = 0; i < k; i++) {
            if (s.charAt(i) == 'a') {
                current_a++;
            }
        }
        max_a = current_a;

        for (int i = k; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                current_a++;
            }
            if (s.charAt(i - k) == 'a') {
                current_a--;
            }
            max_a = Math.max(max_a, current_a);
        }
        System.out.println(max_a);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPNMAO14)