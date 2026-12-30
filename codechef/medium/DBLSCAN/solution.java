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
		    int x = sc.nextInt();
		    
		    int[] a = new int[n];
		    int sum = 0;
		    
		    for(int i = 0; i < n; i++)
		    {
		        a[i] = sc.nextInt();
		        sum += a[i];
		    }
		    int extra = x - sum;
		    int count = 0;
		    
		    for(int i = 0; i < n; i++)
		    {
		        if(a[i] == extra)
		        {
		            count++;
		        }
		    }
		    if(count == 1)
		      System.out.println("Yes");
		    else
		      System.out.println("No");
		}

	}
}
