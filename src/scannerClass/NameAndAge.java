package scannerClass;

import java.util.Scanner;

public class NameAndAge 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name : ");
		String name=sc.next();
		System.out.println("Enter age : ");
		int Age=sc.nextInt();
		System.out.println("Name is " + name +" , you are " + Age +" years old .");
	}

}
