package javaBasicPrograms12;

import java.util.Scanner;
public class BasicProgram8 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		int sum=0;
		int n;
		System.out.println("Enter the numbers");
	    for(int i=1;i<=10;i++)
	    {
	    	n=sc.nextInt();
	        sum=sum+n;   
	    }
	    int avg=sum/10;
	   System.out.println("Average of 10 values are "+avg);
	   sc.close();
	}

}
