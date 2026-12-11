# VACCINQ - Rating 1016

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Chef in Vaccination Queue

There are $N$ people in the vaccination queue, Chef is standing on the $P^{th}$ position from the front of the queue. It takes $X$ minutes to vaccinate a child and $Y$ minutes to vaccinate an elderly person. Assume Chef is an elderly person.

You are given a binary array $A_1, A_2, \dots, A_N$ of length $N$, where $A_i = 1$ denotes there is an elderly person standing on the $i^{th}$ position of the queue, $A_i = 0$ denotes there is a child standing on the $i^{th}$ position of the queue. You are also given the three integers $P, X, Y$. Find the number of minutes after which Chef's vaccination will be completed.

### Input Format
- First line will contain $T$, number of testcases. Then the testcases follow.
- The first line of each test case contains four space-separated integers $N, P, X, Y$.
- The second line of each test case contains $N$ space-separated integer $A_1, A_2,\dots, A_N$.
### Output Format

For each testcase, output in a single line the number of minutes after which Chef's vaccination will be completed.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 100$
- $1 \leq P \leq N$
- $1 \leq X, Y \leq 10$
- $0 \leq A_i \leq 1$
- $A_P = 1$
### Sample 1:
Input
Output

```
3
4 2 3 2
0 1 0 1
3 1 2 3
1 0 1
3 3 2 2
1 1 1

```

```
5
3
6

```

### Explanation:

 **Test case $1$** : The person standing at the front of the queue is a child and the next person is Chef. So it takes a total of $3 + 2 = 5$ minutes to complete Chef's vaccination.

 **Test case $2$** : Chef is standing at the front of the queue. So his vaccination is completed after $3$ minutes.

 **Test case $3$** : Chef is standing at the rear of the queue. So it takes a total of $2 + 2 + 2 = 6$ minutes to complete Chef's vaccination.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:10:57.355Z  

```java
import java.util.Scanner;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Check if there are test cases
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            int p = scanner.nextInt();
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            
            int totalTime = 0;
            // Iterate through the queue up to Chef's position (P-1 in 0-based indexing)
            for (int i = 0; i < p; i++) {
                if (a[i] == 0) {
                    totalTime += x; // Child
                } else {
                    totalTime += y; // Elderly person (including Chef)
                }
            }
            
            System.out.println(totalTime);
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/VACCINQ)