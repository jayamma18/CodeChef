# Nth Fibonacci using Java BigInteger

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given one integer **n**. Your task is to find nth Fibonacci Number. You have to return value of nth fibonacci number in BigInteger.

 **Examples:** 

```
Input: n = 50
Output: 12586269025
Explanation: 50th Fibonacci number is 12586269025.

``` ```
Input: n = 6
Output: 8
Explanation: 6th Fibonacci number is 8.
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T08:57:57.484Z  

```java
import java.math.BigInteger;

class Solution {
    public static BigInteger fib(int n) {
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }

        BigInteger prev2 = BigInteger.ZERO; // F(0)
        BigInteger prev1 = BigInteger.ONE;  // F(1)

        for (int i = 2; i <= n; i++) {
            BigInteger current = prev1.add(prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-fibonacci-number-using-bigintegers/1)