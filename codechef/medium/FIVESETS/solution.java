import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
          Scanner sc = new Scanner(System.in);
          int n = sc.nextInt();
          int s = sc.nextInt();
          
          int ans = s - (4 * n);
          
          if(ans < 0)
          {
               ans = 0;
          }
          System.out.println(ans);
	}
}
