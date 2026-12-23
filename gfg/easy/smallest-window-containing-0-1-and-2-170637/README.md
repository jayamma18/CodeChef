# Smallest Window With 0, 1 and 2

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** consisting only of the characters ' **0'**, ' **1'** and ' **2'**, determine the length of the smallest substring that contains all three characters at least once.

If no such substring exists, return **-1**.

 **Examples :** 

```
Input: s = "10212"
Output: 3
Explanation: The substring "102" is the shortest substring that contains all three characters '0', '1', and '2', so the answer is 3.
``` ```
Input: s = "12121"
Output: -1
Explanation: The character '0' is not present in the string, so no substring can contain all three characters '0', '1', and '2'. Hence, the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T10:44:10.955Z  

```java
class Solution {
    public int smallestSubstring(String s) {
        int last0 = -1, last1 = -1, last2 = -1;
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '0') last0 = i;
            else if (c == '1') last1 = i;
            else if (c == '2') last2 = i;

            if (last0 != -1 && last1 != -1 && last2 != -1) {
                int start = Math.min(last0, Math.min(last1, last2));
                minLen = Math.min(minLen, i - start + 1);
            }
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-window-containing-0-1-and-2--170637/1)