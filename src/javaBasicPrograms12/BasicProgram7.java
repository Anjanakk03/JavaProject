package javaBasicPrograms12;

import java.util.Scanner;
public class BasicProgram7 
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the limit :");
		int n=sc.nextInt();
        int first=0,second=1;
        System.out.println("Fibonacci series upto "+n +" is");
        for(int i=0;i<n;i++)
        {
        	System.out.println(first +" ");
        	int next=first+second;
        	first=second;
        	second=next;
        }
	sc.close();
	}
	

}