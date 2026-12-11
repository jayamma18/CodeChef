import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of test cases
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int k = scanner.nextInt();
            
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            
            boolean allPassed = true;
            boolean firstMPassed = true;
            
            // Check the conditions
            for (int i = 0; i < n; i++) {
                if (a[i] == 0) {
                    allPassed = false;
                    if (i < m) {
                        firstMPassed = false;
                    }
                }
            }
            
            // Output the score according to the problem rules
            if (allPassed) {
                System.out.println(100);
            } else if (firstMPassed) {
                System.out.println(k);
            } else {
                System.out.println(0);
            }
        }
        
        scanner.close();
    }
}