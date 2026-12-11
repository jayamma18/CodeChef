# CARVANS - Rating 1264

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Carvans

Most problems on CodeChef highlight chef's love for food and cooking but little is known about his love for racing sports. He is an avid Formula 1 fan. He went to watch this year's Indian Grand Prix at New Delhi. He noticed that one segment of the circuit was a long straight road. It was impossible for a car to overtake other cars on this segment. Therefore, a car had to lower down its speed if there was a slower car in front of it. While watching the race, Chef started to wonder how many cars were moving at their maximum speed.

Formally, you're given the maximum speed of N cars in the order they entered the long straight segment of the circuit. Each car prefers to move at its maximum speed. If that's not possible because of the front car being slow, it might have to lower its speed. It still moves at the fastest possible speed while avoiding any collisions. For the purpose of this problem, you can assume that the straight segment is infinitely long.

Count the number of cars which were moving at their maximum speed on the straight segment.

### Input

The first line of the input contains a single integer T denoting the number of test cases to follow. Description of each test case contains 2 lines. The first of these lines contain a single integer N, the number of cars. The second line contains N space separated integers, denoting the maximum speed of the cars in the order they entered the long straight segment.

### Output

For each test case, output a single line containing the number of cars which were moving at their maximum speed on the segment.

### Constraints

1 ≤ T ≤ 100
1 ≤ N ≤ 10,000
All speeds are distinct positive integers that fit in a 32 bit signed integer.
Each input file will not be larger than 4 MB (4,000,000,000 bytes) in size.

 **WARNING!**  The input files are very large. Use faster I/O.

### Sample 1:
Input
Output

```
3
1
10
3
8 3 6
5
4 5 1 2 3
```

```
1
2
2
```

### Explanation:

 **Test case $1$:**  There is only $1$ car. Thus, it can move at its maximum speed.

 **Test case $2$:**  The first car moves at speed $8$. The second car can move at speed $3$ without colliding with the first car. For the third car, if it moves at speed $6$, it would collide with the second car after some finite amount of time. The maximum speed at which the third car can move avoiding any collision is $3$. Thus, $2$ cars can move at their maximum speed.

 **Test case $3$:**  Following are the maximum speeds of all the cars.

- The first car moves at a maximum speed of $4$.
- The maximum speed at which the second car can move without colliding is $4$.
- The third car can move at its maximum speed which is $1$.
- The maximum speed at which the fourth car can move without colliding is $1$.
- The maximum speed at which the fifth car can move without colliding is $1$.

Thus, two cars can move at their maximum speed. These cars are car $1$ and $3$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:12:45.770Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

class Carvans {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        // Read number of test cases
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            
            // Read the speeds of the cars
            st = new StringTokenizer(br.readLine());
            
            int count = 0;
            int minSpeed = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                int currentSpeed = Integer.parseInt(st.nextToken());
                
                // If the current car's speed is less than or equal to the minimum speed 
                // of the cars in front of it, it moves at its maximum speed.
                if (currentSpeed <= minSpeed) {
                    count++;
                    minSpeed = currentSpeed; // Update the minimum speed for subsequent cars
                }
            }
            sb.append(count).append("\n");
        }
        System.out.print(sb);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CARVANS)