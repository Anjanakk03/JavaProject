package scannerClass;

import java.util.Scanner;

public class PracticeReverseString 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string : ");
	    String s=sc.next();
	    String rev="";
	    for(int i=s.length()-1;i>=0;i--)
	    {
	    	rev=rev+s.charAt(i);
	    }
	    System.out.println("Reverse of entered String is : "+ rev);
	    if(s==rev)
	    {
	    	System.out.println("Entered string is palindrome");
	    }
	    else
	    {
	    	System.out.println("String is not a palindrome");
	    }
	}

}
