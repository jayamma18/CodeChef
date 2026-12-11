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