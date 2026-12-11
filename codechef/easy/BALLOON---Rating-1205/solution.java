import java.util.*;
import java.lang.*;
import java.io.*;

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
            int ans = 0;
            
            for (int i = 1; i <= n; i++) {
                int id = scanner.nextInt();
                // If the problem ID is between 1 and 7, update our answer to the current 1-based index
                if (id >= 1 && id <= 7) {
                    ans = i;
                }
            }
            
            System.out.println(ans);
        }
        
        scanner.close();
    }
}