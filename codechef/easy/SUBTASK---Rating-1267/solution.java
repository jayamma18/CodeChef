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