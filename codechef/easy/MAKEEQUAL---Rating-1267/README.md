# MAKEEQUAL - Rating 1267

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Make them equal

Chef has an array $A$ having $N$ elements. Chef wants to make all the elements of the array equal by repeating the following move.

- Choose any integer $K$ between $1$ and $N$ (inclusive). Then choose $K$ distinct indices $i_1, i_2, \dots, i_K$, and increase the values of $A_{i_1}, A_{i_2}, \dots, A_{i_K}$ by $1$.

Find the minimum number of moves required to make all the elements of the array equal.

### Input Format
- The first line contains $T$ denoting the number of test cases. Then the test cases follow.
- The first line of each test case contains a single integer $N$ denoting the number of elements in $A$.
- The second line of each test case contains $N$ space separated integers $A_1, A_2, \dots, A_N$.
### Output Format

For each test case, print a single line containing one integer denoting the minimum number of moves required to make all the elements of the array equal.

### Constraints
- $1 \leq T \leq 10^4$
- $1 \leq N \leq 10^5$
- $1 \leq A_i \leq 10^5$
- The sum of $N$ over all test cases does not exceed $10^5$.
### Sample 1:
Input
Output

```
2
3
1 3 1
3
2 2 2
```

```
2
0
```

### Explanation:
- Test Case $1$: In the first move, Chef can choose $K = 2$, and choose the indices $\{1, 3\}$. After increasing $A_1$ and $A_3$ by $1$, the array will become $[2, 3, 2]$. In the second move, Chef can choose $K = 2$, and choose the indices $\{1, 3\}$. After increasing $A_1$ and $A_3$ by $1$, the array will become $[3, 3, 3]$, and hence all the elements become equal.
- Test Case $2$: All the elements of the array are equal, hence no move is required.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:17:42.178Z  

```java
import java.util.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        // Read number of test cases
        int t = Integer.parseInt(br.readLine().trim());
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            st = new StringTokenizer(br.readLine());
            
            int minVal = Integer.MAX_VALUE;
            int maxVal = Integer.MIN_VALUE;
            
            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(st.nextToken());
                if (x < minVal) {
                    minVal = x;
                }
                if (x > maxVal) {
                    maxVal = x;
                }
            }
            
            // The minimum moves required is max - min
            sb.append((maxVal - minVal)).append("\n");
        }
        
        System.out.print(sb);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAKEEQUAL)