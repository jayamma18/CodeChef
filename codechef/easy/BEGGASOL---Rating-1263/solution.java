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