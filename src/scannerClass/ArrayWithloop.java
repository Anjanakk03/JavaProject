package scannerClass;
import java.util.Scanner;
public class ArrayWithloop 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of array : ");
	    int arr=sc.nextInt();
	    int [] a=new int[arr];
	    System.out.print("Enter the numbers upto "+arr +" :");
	    for(int i=0;i<arr;i++)
	    {
	    	a[i]=sc.nextInt();
	    }
	    System.out.println("Entered numbers are : ");
	    for(int i=0;i<arr;i++)
	    {
	    	System.out.println(a[i]);
	    }  
	}
}
