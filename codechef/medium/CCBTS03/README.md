# CCBTS03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Chef has **N** laddus, **i** -th of which has a size **si**. There are no two laddues with equal size, i.e. all the laddus have different sizes.

There are **K** children that came to meet Chef today. Chef wants to give a single laddu to each of these **K** children. Also, he wants to minimize the difference in the sizes which the children get, i.e. he wants to minimize the maximum difference in the sizes of the laddus distributed. This is because children feel jealous of each other if the other one has a bigger laddu that him/her.

In other words, find a subset of size **K** which minimizes the value of *max_element of the subset - min_element of the subset*, and output this minimum difference.

### Input

The first line of the input contains an integer **T** denoting the number of test cases. The description of **T** test cases follows.

The first line of each test case contains two space separated integers **N, K**.

The second line of each test case contains **N** space separated denoting the array **s** 

### Output

For each test case, output a single integer corresponding to the minimum difference in the sizes of the laddus distributed to the children.

### Constraints
- **1 ≤ T ≤ 10** 
- **1 ≤ K ≤ N ≤ 105** 
- **1 ≤ si ≤ 109** 
### Example
```
Input
3
4 1
3 4 2 5
5 2
1 5 3 7 9
6 3
1 12 7 9 5 17

Output
0
2
4

```

### Explanation

 **Example 1.** There is only one child, so Chef can give him any laddu. The difference between maximum and minimum size of the laddu will be zero.

 **Example 2.** There are two children now. Chef can give one child a laddu of size 5 and other of 7. The difference between the maximum and minimum size of the laddu will is 2. It's impossible for Chef to get lower difference between the sizes of laddus.

 **Example 3.** There are three children now. Chef can give one child a laddu of size 5 and other of 7, and the remaining one as 9. The difference between the maximum and minimum size of the laddu will is 4. This is the minimum possible difference between the sizes of laddu that Chef can get.

## Solution

**Language:** Java  
**Runtime:** 0.67 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T05:32:29.771Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder out = new StringBuilder();
		String line =br.readLine();
		if(line == null) return;
		int T = Integer.parseInt(line.trim());
		while(T-- > 0) {
		    StringTokenizer st =new StringTokenizer(br.readLine());
		    int N = Integer.parseInt(st.nextToken());
		    int K = Integer.parseInt(st.nextToken());
		    long[] s = new long[N];
		    st = new StringTokenizer(br.readLine());
		    for(int i = 0; i<N; i++){
		        while(!st.hasMoreTokens()){
		            st = new StringTokenizer(br.readLine());
		        }
		        s[i] = Long.parseLong(st.nextToken());
		    }
		    if(K == 1){
		        out.append(0).append('\n');
		        continue;
		    }
		    Arrays.sort(s);
		    long minDiff = Long.MAX_VALUE;
		    for(int i=0; i<=N-K; i++){
		        long diff = s[i+ K -1] - s[i];
		        if(diff < minDiff){
		            minDiff = diff;
		        }
		    }
		    out.append(minDiff).append('\n');
		    
		}
		System.out.print(out.toString());

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CCBTS03)