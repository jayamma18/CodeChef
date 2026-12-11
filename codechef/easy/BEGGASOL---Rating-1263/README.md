# BEGGASOL - Rating 1263

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Gasoline Introduction

There are $N$ cars (numbered $1$ through $N$) on a circular track with length $N$. For each $i$ ($2 \le i \le N$), the $i$-th of them is at a distance $i-1$ clockwise from car $1$, i.e. car $1$ needs to travel a distance $i-1$ clockwise to reach car $i$. Also, for each valid $i$, the $i$-th car has $f_i$ litres of gasoline in it initially.

You are driving car $1$ in the clockwise direction. To move one unit of distance in this direction, you need to spend $1$ litre of gasoline. When you pass another car (even if you'd run out of gasoline exactly at that point), you steal all its gasoline. Once you do not have any gasoline left, you stop.

What is the total clockwise distance travelled by your car?

### Input
- The first line of the input contains a single integer $T$ denoting the number of test cases. The description of $T$ test cases follows.
- The first line of each test case contains a single integer $N$.
- The second line contains $N$ space-separated integers $f_1, f_2, \ldots, f_N$.
### Output

For each test case, print a single line containing one integer ― the total clockwise distance travelled.

### Constraints
- $1 \le T \le 100$
- $1 \le N \le 100$
- $0 \le f_i \le 100$ for each valid $i$
### Subtasks

 **Subtask #1 (100 points):**  original constraints

### Sample 1:
Input
Output

```
3
5
3 0 0 0 0
5
1 1 1 1 1
5
5 4 3 2 1
```

```
3
5
15
```

### Explanation:

 **Test case $1$:**  The car starts with $3$ liters of gasoline. Using this, the car can travel $3$ units. On its journey, there is no other car having gasoline. Thus, the car stops after $3$ units.

 **Test case $2$:**  The car starts with $1$ liter of gasoline.

- After traveling $1$ unit, it passes another car with $1$ liter gasoline. Thus, the amount of gasoline left after traveling $1$ unit is $1$ liter.
- After traveling $2$ units, it passes another car with $1$ liter gasoline. Thus, the amount of gasoline left after traveling $2$ units is $1$ liter.
- After traveling $3$ units, it passes another car with $1$ liter gasoline. Thus, the amount of gasoline left after traveling $3$ units is $1$ liter.
- After traveling $4$ units, it passes another car with $1$ liter gasoline. Thus, the amount of gasoline left after traveling $4$ units is $1$ liter.
- After traveling $5$ units, there is no car with gasoline. Thus, the car stops after $5$ units.

 **Test case $3$:**  The car starts with $5$ liters of gasoline.

- After traveling $1$ unit, it passes another car with $4$ liters gasoline. Thus, the amount of gasoline left after traveling $1$ unit is $5-1+4 = 8$ liters.
- After traveling $2$ units, it passes another car with $3$ liters gasoline. Thus, the amount of gasoline left after traveling $2$ units is $8-1+3 = 10$ liters.
- After traveling $3$ units, it passes another car with $2$ liters gasoline. Thus, the amount of gasoline left after traveling $3$ units is $10-1+2 = 11$ liters.
- After traveling $4$ units, it passes another car with $1$ liter gasoline. Thus, the amount of gasoline left after traveling $4$ units is $11-1+1 = 11$ liters.
- After traveling $5$ units, there is no car with gasoline. Thus, after $5$ units, $10$ liters of gasoline is left.

The car can move $10$ more units using the leftover gasoline. The total distance travelled is $15$ units.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:12:13.679Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
		if (!scanner.hasNextInt()) return;
		int t = scanner.nextInt();
		
		while (t-- > 0) {
			int n = scanner.nextInt();
			int[] arr = new int[n];
			for (int i = 0; i < n; i++) {
				arr[i] = scanner.nextInt();
			}
			
			int ans = 0;
			int left = 0;
			boolean stopped = false;
			
			for (int i = 0; i < n; i++) {
				left += arr[i];
				if (left == 0) {
					stopped = true;
					break;
				}
				left--;
				ans++;
			}
			
			if (!stopped) {
				ans += left;
			}
			
			System.out.println(ans);
		}
		scanner.close();
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/BEGGASOL)