# SLDW0105

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array of integers and you need to find a subarray of size $K$ that has the minimum sum in all the subarray of size $K$.

### Input Format
- The first line contains two integers $N$ and $K$, representing the size of the array and the size of the subarray, respectively.
- The second line contains $N$ space-separated integers representing the elements of the array.
### Output Format

Output a single integer representing the minimum sum of a subarray of size $K$.

### Constraints
- $1 \leq N \leq 10^5$
- $1 \leq K \leq N$
- $0 \leq |A[i]| \leq 10^9$
### Sample 1:
Input
Output
```
10 3
1 2 3 4 5 6 7 8 9 10
```
```
6
```
### Explanation:

The subarray with the minimum sum of size 3 is [1, 2, 3], and the sum is 6.

### Sample 2:
Input
Output
```
5 2
4 3 2 1 5
```
```
3
```
### Explanation:

The subarray with the minimum sum of size 2 is [1, 2], and the sum is 3.

## Solution

**Language:** Java  
**Runtime:** 0.61 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T06:08:27.006Z  

```java
import java.util.Scanner;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        // Write your code here
        long s=0;
        for(int i=0;i<k;i++)
        s+=arr[i];
        long su=s;
        for(int i=k;i<n;i++){
            su+=arr[i];
            su-=arr[i-k];
            if(su<s) s=su;
            
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        System.out.println(findMinSumSubarray(n, k, arr));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SLDW0105)