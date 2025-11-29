package JavaPractice;

import java.util.Scanner;

public class ProductTable {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
        int n=sc.nextInt();
        System.out.println("Enter the limit :");
        int j=sc.nextInt();
        System.out.println("Multiplication Table of "+ n);
        for(int i=1;i<=j;i++)
        {
        	System.out.println(i+"*"+n +" = "+(i*n));
        }
        sc.close();
	}

}
