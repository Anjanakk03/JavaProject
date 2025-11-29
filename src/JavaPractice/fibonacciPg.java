package JavaPractice;

import java.util.Scanner;

public class fibonacciPg 
{
	public static void main(String[] args) 
	{
       System.out.println("Enter the limit");
       Scanner sc=new Scanner(System.in);
       int limit =sc.nextInt();
       int frst=0;
       int scnd=1;
       int next;
       System.out.println("Fibonacci series upto "+ limit+" :" );
       for(int i=0;i<limit;i++)
       {
    	   System.out.println(frst +" ");
    	   next=frst+scnd;
    	   frst=scnd;
    	   scnd=next;
       }
       sc.close();
	}

}

