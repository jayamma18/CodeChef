# AVGFLEX - Rating 1442

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Average Flex

There are $N$ students in a class, where the $i$-th student has a score of $A_i$.

The $i$-th student will  *boast*  if and only if the number of students scoring less than or equal $A_i$ is greater than the number of students scoring greater than $A_i$.

Find the number of students who will boast.

### Input Format
- The first line contains $T$ - the number of test cases. Then the test cases follow.
- The first line of each test case contains a single integer $N$ - the number of students.
- The second line of each test case contains $N$ integers $A_1, A_2, \dots, A_N$ - the scores of the students.
### Output Format

For each test case, output in a single line the number of students who will boast.

### Constraints
- $1 \leq T \leq 1000$
- $1 \leq N \leq 100$
- $0 \leq A_i \leq 100$
### Sample 1:
Input
Output

```
3
3
100 100 100
3
2 1 3
4
30 1 30 30

```

```
3
2
3

```

### Explanation:
- Test case $1$: All three students got the highest score. So all three of them will boast.
- Test case $2$: Only the student with score $1$ will not be able to boast.
- Test case $3$: Only the student with score $1$ will not be able to boast.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:18:32.469Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        // Check if there are test cases
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] freq = new int[101]; // Since 0 <= Ai <= 100
            
            for (int i = 0; i < n; i++) {
                int score = sc.nextInt();
                freq[score]++;
            }
            
            int ans = 0;
            int countLessOrEqual = 0;
            
            // Iterate through all possible scores from 0 to 100
            for (int i = 0; i <= 100; i++) {
                countLessOrEqual += freq[i];
                // If students with score i have strictly more students <= score i 
                // than students > score i, then all students with score i boast.
                if (countLessOrEqual > n - countLessOrEqual) {
                    ans += freq[i];
                }
            }
            
            System.out.println(ans);
        }
        
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/AVGFLEX)