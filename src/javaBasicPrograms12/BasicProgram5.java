package javaBasicPrograms12;

import java.util.Scanner;

public class BasicProgram5 {

	public static void main(String[] args) {
		int reverse=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num=sc.nextInt();
		while(num>0) 
		{
			int remainder= num % 10;
			reverse=reverse*10 +remainder;   
			num/=10;       
		}
		System.out.println("Reverse of the Entered number is " + reverse);
		sc.close();
	}

}
