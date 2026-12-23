import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int x = sc.nextInt();
		int y = sc.nextInt();
		
		int a = x- x / 10 - y;
		int b = (x - y) - ( x - y) / 10;
		
		System.out.println(Math.min(a,b));
		

	}
}
