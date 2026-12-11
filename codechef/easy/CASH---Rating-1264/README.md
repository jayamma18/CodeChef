# CASH - Rating 1264

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T06:12:47.859Z  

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

[View on CodeChef](https://www.codechef.com/problems/CASH)