# Queue Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Queue **q[]** containing integer elements, traverse the queue and return all its elements in an array.

 **Examples:** 

```
Input : q[] = [3, 4, 2, 2, 4]
Output : 3 4 2 2 4 
``` ```
Input : q[] = [3, 2, 2, 7]
Output : 3 2 2 7 
```

## Solution

**Language:** Java  
**Runtime:** 1.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T08:51:21.561Z  

```java
class Solution {
    public ArrayList<Integer> queueTraversal(Queue<Integer> q) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int x : q) {
            result.add(x);
        }

        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/queue-traversal-1594111322/1)