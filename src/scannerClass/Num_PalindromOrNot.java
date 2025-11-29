package scannerClass;


import java.util.Scanner;

public class Num_PalindromOrNot {

	public static void main(String[] args) 
	{
		int reverse=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num=sc.nextInt();
		int temp=num;
		while(num>0) 
		{
			int remainder= num % 10;
			reverse=reverse*10 +remainder;  
			num/=10; 
		}
		if(temp==reverse)
		{
		System.out.println("Number is palindrome");
		
		}
		else 
		{	
		 System.out.println("Not a palindrome");	
		}
	}

}
