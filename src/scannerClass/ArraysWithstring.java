//One dimensional array


package scannerClass;
import java.util.Scanner;
public class ArraysWithstring {

	public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number of names :");
	int n=sc.nextInt();
	sc.nextLine();
//	System.out.println("Enter the name");
	String [] Sname=new String[n];
	for(int i=0;i<n;i++)
	{
		
		System.out.print("Enter the name"+(i+1)+" :");
		Sname[i]=sc.nextLine();
	}
	for(String name:Sname)
	{
		
		System.out.println("Entered names are :"+name);
	}
	}
	

}
