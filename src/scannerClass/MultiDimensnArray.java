package scannerClass;
import java.util.Scanner;
public class MultiDimensnArray
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number of rows : ");
		int m=sc.nextInt();
		System.out.print("Enter the number of columns : ");
		int n=sc.nextInt();
		int a[][]=new int[m][n];	
		System.out.print("Enter the elements with dimension "+m + " "+ n+" :");
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
				sc.nextLine();
			}
		}
		System.out.println("The matrix is ");
		for(int i=0;i<m;i++)
		{   
			for(int j=0;j<n;j++)
			{   
				System.out.print(+a[i][j] +" "); //dont use println here only use print
		
			}
			System.out.println();
		}	
	}
}