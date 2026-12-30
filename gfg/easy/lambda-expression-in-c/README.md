# Lambda Expression

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You need to use lambda expression to calculate square of a given number **n**.

 **Examples :** 

```
Input: n = 5 
Output: 25
``` ```
Input: n = 6
Output: 36

```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T09:01:31.058Z  

```java
class Solution {
    @FunctionalInterface
    interface IntUnaryOp {
        int apply(int x);
    }

    public static int square(int n) {
        IntUnaryOp sq = x -> x * x;
        return sq.apply(n);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lambda-expression-in-c/1)