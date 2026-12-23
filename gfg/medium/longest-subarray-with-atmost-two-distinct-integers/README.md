# Longest Subarray with Atmost 2 Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** consisting of positive integers, your task is to find the length of the longest subarray that contains at most two distinct integers.

 **Examples:** 

```
Input: arr[] = [2, 1, 2]
Output: 3
Explanation: The entire array [2, 1, 2] contains at most two distinct integers (2 and 1). Hence, the length of the longest subarray is 3.
``` ```
Input: arr[] = [3, 1, 2, 2, 2, 2]
Output: 5
Explanation: The longest subarray containing at most two distinct integers is [1, 2, 2, 2, 2], which has a length of 5.
```

## Solution

**Language:** Java  
**Runtime:** 1.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T10:46:23.832Z  

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalElements(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {
            int curr = arr[right];
            freq.put(curr, freq.getOrDefault(curr, 0) + 1);

            while (freq.size() > 2) {
                int drop = arr[left];
                int count = freq.get(drop) - 1;
                if (count == 0) {
                    freq.remove(drop);
                } else {
                    freq.put(drop, count);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-subarray-with-atmost-two-distinct-integers/1)