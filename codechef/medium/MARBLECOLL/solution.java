import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();
		
		while(t-- > 0)
		{
		    
		    int n = sc.nextInt();
		    
		    int[] a = new int[n];
		    
		    for(int i = 0; i < n; i++)
		    {
		        a[i] = sc.nextInt();
		    }
		    Arrays.sort(a);
		    
		    int min = a[0];
		    int sum = 0;
		    
		    for(int i = 0; i < n; i++)
		    {
		        sum += a[i];
		    }
		    int ans = sum;
		    
		    for(int k = 1; k < n; k++)
		    {
		        sum -= a[n-k];
		        
		        int cost = sum + (2 * k * min);
		        
		        if(cost < ans){
		            ans = cost;
		        }
		        
		    }
		    System.out.println(ans);
		}

	}
}
