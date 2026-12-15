# Merge Two Sorted Lists

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one  **sorted**  list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return  *the head of the merged linked list*.

 

 **Example 1:** 

```
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]

```

 **Example 2:** 

```
Input: list1 = [], list2 = []
Output: []

```

 **Example 3:** 

```
Input: list1 = [], list2 = [0]
Output: [0]

```

 

 **Constraints:** 

- The number of nodes in both lists is in the range [0, 50].
- -100 <= Node.val <= 100
- Both list1 and list2 are sorted in non-decreasing order.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.9 MB (beats 18.69%)  
**Submitted:** 2026-12-15T07:03:42.575Z  

```java
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode DummyNode = new ListNode(-100);
        ListNode anotherDummyNode = DummyNode;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                DummyNode.next = list1;
                list1 = list1.next;
            } else {
                DummyNode.next = list2;
                list2 = list2.next;
            }
            DummyNode = DummyNode.next;
        }

        DummyNode.next = (list1 != null) ? list1 : list2;

        return anotherDummyNode.next;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/merge-two-sorted-lists/)