package JavaPractice;

import java.util.Scanner;

public class EvenAndOdd {

	public static void main(String[] args) 
	{
		System.out.println("Enter the limit");
		Scanner sc=new Scanner(System.in);
		int l=sc.nextInt();
		int even=0;
		int odd=0;
		System.out.println("Enter the numbers :");
		for(int i=1;i<=l;i++)
		{
			int n=sc.nextInt();
		if(n%2==0)
		{
			even++;
		}
		else
		{
			odd++;
		}
		}
		System.out.println("Even count "+ even);
		System.out.println("Odd count "+ odd);
		sc.close();
		}
	}


