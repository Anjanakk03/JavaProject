package scannerClass;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) 
	{   int i=0;
	    
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s=sc.next();
		int j=s.length()-1;
		String rev="";
		for( i=0;i>j;i++)
		{
			rev=rev+s.charAt(i);
		}
		if(s.charAt(i)!=s.charAt(j)) 
		{
		System.out.println("not a palindrome");	
		}
		else
		{
			System.out.println("Palindrome");
		}
	}
}


