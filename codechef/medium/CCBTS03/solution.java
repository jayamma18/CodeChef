import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int k=sc.nextInt();
		    int[] a=new int[n];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		    }
		    Arrays.sort(a);
		    int min=Integer.MAX_VALUE;
		    for(int i=0;i<=n-k;i++){
		        int diff=a[i+k-1]-a[i];
		        min=Math.min(min,diff);
		    }
		    
		    System.out.println(min);
		    
		}

	}
}
