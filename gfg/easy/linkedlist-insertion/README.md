# Array to LinkedList in Java

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array **arr[]**. The task is to insert elements of given array to an LinkedList and return it.

 **Example 1:** 

```
Input: arr[] = [1, 2, 3, 4]
Output: 1 2 3 4
Explanation: Simply insert into LL and return it.
``` ```
Input: arr[] = [3, 2, 1]
Output: 3 2 1 
Explanation: Simply insert into LL and return it.
```

## Solution

**Language:** Java  
**Runtime:** 0.25 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T08:38:07.022Z  

```java
import java.util.LinkedList;

class Solution {
    public static LinkedList<Integer> insertion(int arr[]) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int val : arr) {
            list.add(val);
        }
        return list;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/linkedlist-insertion/1)