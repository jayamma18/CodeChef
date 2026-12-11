import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Read N, M, and K
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int k = scanner.nextInt();
        
        int eligibleCount = 0;
        
        // Process each student
        for (int i = 0; i < n; i++) {
            int totalTime = 0;
            
            // Sum up the time spent on K lectures
            for (int j = 0; j < k; j++) {
                totalTime += scanner.nextInt();
            }
            
            // Read the number of questions asked
            int questionsAsked = scanner.nextInt();
            
            // Check the criteria for getting a certificate
            if (totalTime >= m && questionsAsked <= 10) {
                eligibleCount++;
            }
        }
        
        // Print the final count of eligible participants
        System.out.println(eligibleCount);
        scanner.close();
    }
}