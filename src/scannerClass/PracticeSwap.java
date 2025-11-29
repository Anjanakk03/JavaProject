package scannerClass;

import java.util.Scanner;

public class PracticeSwap {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers : ");
		int a=sc.nextInt();
		int b= sc.nextInt();
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println(" after swap a is " + a+" and b is " +b);
	}

}
