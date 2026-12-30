# Java Stream Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array arr[], implement functions using Java Streams:

- **double streamAverage(int[] arr):** Return the average of all elements in the array as a double.
- **int streamMin(int[] arr):** Return the minimum element in the array.
- **int streamMax(int[] arr):** Return the maximum element in the array.
- **int streamSum(int[] arr):** Return the sum of all elements in the array.
- **int streamFilter(int[] arr):** Return the maximum odd element in the array. If no odd element exists, return -1.

Your task is to complete the five methods in the Solution class. The driver code will handle printing the results.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4]
Output: [2.5, 1, 4, 10, 3]
Explanation:
Average: (1 + 2 + 3 + 4) / 4 = 2.5
Min: Minimum element is 1
Max: Maximum element is 4
Sum: 1 + 2 + 3 + 4 = 10
Filter: Maximum odd element is 3.
``` ```
Input: arr[] = [10, 5, 20]
Output: [11.666666666666666, 5, 20, 35, 5]
Explanation:
Average: 35 / 3 = 11.666666666666666
Min: Minimum element is 5
Max: Maximum element is 20
Sum: 10 + 5 + 20 = 35
Filter: Maximum odd element is 5.
```

## Solution

**Language:** Java  
**Runtime:** 0.27 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T08:35:18.139Z  

```java
import java.util.Arrays;

class Solution {
    public double streamAverage(int[] arr) {
        return Arrays.stream(arr).average().orElse(0.0);
    }

    public int streamMin(int[] arr) {
        return Arrays.stream(arr).min().orElse(0);
    }

    public int streamMax(int[] arr) {
        return Arrays.stream(arr).max().orElse(0);
    }

    public int streamSum(int[] arr) {
        return Arrays.stream(arr).sum();
    }

    public int streamFilter(int[] arr) {
        return Arrays.stream(arr)
                     .filter(x -> x % 2 != 0)
                     .max()
                     .orElse(-1);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-streams-average/1)