package scannerClass;
import java.util.Scanner;

public class ScannerProgram 
{
		public static void main(String[] args) 
		{
			Scanner obj=new Scanner(System.in); //scanner class object creation
		    System.out.println("Enter two numbers : ");
		    
		    int a=obj.nextInt();// calling
		    int b=obj.nextInt();
		    int sum=a+b;
		    System.out.println("Sum of entered numbers = " + sum);
		}
}
