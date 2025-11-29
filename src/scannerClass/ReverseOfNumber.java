package scannerClass;
import java.util.Scanner;
public class ReverseOfNumber 
{
	
		public static void main(String[] args) 
		{   int reverse=0;
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter a number : ");
			int num=sc.nextInt();
			while(num>0) // 123 ,12, 1 ,0
			{
				int remainder= num % 10;//get last digit of num ,123 % 10=3, next 12 %10=2 ,next 2%10=1
			
				reverse=reverse*10 +remainder;   //  reverse=0 ,reverse=0*10+3,now reverse=3 ,3*10+2=32 ,32*10+1
			
				num/=10;       //123 /=10=12   ,12/10=2                             
				
			}
			System.out.println("Reverse of the Entered number is " + reverse);
			
		}
	}

