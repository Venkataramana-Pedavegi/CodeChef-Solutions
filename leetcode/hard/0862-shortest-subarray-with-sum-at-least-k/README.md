# Shortest Subarray with Sum at Least K

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer array `nums` and an integer `k`, return *the length of the shortest non-empty **subarray** of* `nums` *with a sum of at least* `k`. If there is no such **subarray**, return `-1`.

A **subarray** is a **contiguous** part of an array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1], k = 1
Output: 1

```

 **Example 2:** 

```
Input: nums = [1,2], k = 4
Output: -1

```

 **Example 3:** 

```
Input: nums = [2,-1,2], k = 3
Output: 3

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-105 <= nums[i] <= 105`
- `1 <= k <= 109`

## Solution

**Language:** Java  
**Runtime:** 20 ms (beats 90.71%)  
**Memory:** 66.3 MB (beats 28.75%)  
**Submitted:** 2026-12-26T17:53:02.302Z  

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int minLen = n + 1;
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!dq.isEmpty() && prefix[i] - prefix[dq.peekFirst()] >= k) {
                minLen = Math.min(minLen, i - dq.pollFirst());
            }

            while (!dq.isEmpty() && prefix[i] <= prefix[dq.peekLast()]) {
                dq.pollLast();
            }

            dq.offerLast(i);
        }

        return minLen <= n ? minLen : -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/)