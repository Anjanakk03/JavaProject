package javaBasicPrograms12;
import java.util.Scanner;
public class BasicProgram6
{
   public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the limit :");
	int n=sc.nextInt();
	int Even_sum=0,Odd_sum=0;
	System.out.println("Enter the numbers : ");
	for(int i=1;i<=n;i++)
	{
		System.out.println(i);
	}
	for(int i=1;i<=n;i++)
	{
		if(i%2==0)
		{
			Even_sum=Even_sum+i;
		}
		else 
		{
			Odd_sum=Odd_sum+i;
		}
	}
	System.out.println("Even numbers sum is "+Even_sum);
	System.out.println("Odd numbers sum is "+Odd_sum);
	sc.close();
	}

}
