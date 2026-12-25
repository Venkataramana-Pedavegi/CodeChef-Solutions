# Count Number of Nice Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` and an integer `k`. A continuous subarray is called **nice** if there are `k` odd numbers on it.

Return *the number of **nice** sub-arrays*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,2,1,1], k = 3
Output: 2
Explanation: The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].

```

 **Example 2:** 

```
Input: nums = [2,4,6], k = 1
Output: 0
Explanation: There are no odd numbers in the array.

```

 **Example 3:** 

```
Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
Output: 16

```

 

 **Constraints:** 

- `1 <= nums.length <= 50000`
- `1 <= nums[i] <= 10^5`
- `1 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 59.29%)  
**Memory:** 59.3 MB (beats 14.81%)  
**Submitted:** 2026-12-25T09:32:06.172Z  

```java
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) return 0;

        int left = 0;
        int oddCount = 0;
        int totalSubarrays = 0;

        for (int right = 0; right < nums.length; right++) {
            // Check if nums[right] is odd
            if (nums[right] % 2 != 0) {
                oddCount++;
            }

            // Shrink window until oddCount <= k
            while (oddCount > k) {
                if (nums[left] % 2 != 0) {
                    oddCount--;
                }
                left++;
            }

            // All subarrays ending at 'right' starting from 'left' to 'right' are valid
            totalSubarrays += (right - left + 1);
        }

        return totalSubarrays;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-number-of-nice-subarrays/)