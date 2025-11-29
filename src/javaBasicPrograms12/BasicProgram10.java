package javaBasicPrograms12;

import java.util.Scanner;

public class BasicProgram10 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number : ");
		int num=sc.nextInt();
		int org=num;
		int sum=0;
		while(num>0)
		{
		  int remainder=num%10;
		  sum=sum+( remainder* remainder* remainder);
          num=num/10;		
		}
		if(sum==org)
		{
			System.out.println(org+" is a Arms1trong number");
		}
		else
		{
			System.out.println(org+"not an Armstrong number");
		}
		sc.close();
	}

}



