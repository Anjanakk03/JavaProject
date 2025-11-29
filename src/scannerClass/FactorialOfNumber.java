package scannerClass;
import java.util.Scanner;
public class FactorialOfNumber 
{
	public static void main(String[] args) 
	{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number : ");
    int num=sc.nextInt();
    int fact=1;
    if(num<1)
    { 
    	System.out.println("null");
    }
    else
    {
    for(int i=1;i<=num;i++)
    {
    	fact= fact*i;
    }
    System.out.println("Factorial of entered number is " +fact);
	}
	}
}
