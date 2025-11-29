package JavaPractice;

import java.util.Scanner;

public class PstvAndNgtvCount 
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int ar_size=sc.nextInt();
		int Array[]=new int[ar_size];
		int positive=0;
		int negative=0;
		int zeros=0;
		System.out.println("Enter the "+ar_size + "numbers  ");
		for(int i=0;i<ar_size;i++)
		{
			Array[i]=sc.nextInt();
			if(Array[i]>0)
			{
				positive++;
			}
			else if(Array[i]<0)
			{
				negative++;
			}
			else
			{
				zeros++;
			}
		}
		 for(int i=0;i<ar_size;i++)
		 {
			 System.out.println(Array[i]);
		 }
		 System.out.println("Positive numbers count = "+positive);
		 System.out.println("Negative numbers count = "+negative);
		 System.out.println("Zero count = "+zeros);
		 sc.close();
	}
}
