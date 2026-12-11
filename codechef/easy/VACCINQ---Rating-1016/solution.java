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