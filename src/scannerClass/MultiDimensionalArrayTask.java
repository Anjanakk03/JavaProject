package scannerClass;

import java.util.Scanner;

public class MultiDimensionalArrayTask 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number of rows : ");
		int m=sc.nextInt();
		System.out.print("Enter the number of columns : ");
		int n=sc.nextInt();
		String a[][]=new String[m][n];	
		System.out.print("Enter the dimension"+m + " "+ n+" :");
		for(int i=0;i<m;i++)
		{
		
			for(int j=0;j<n;j++)
			{   
				
				a[i][j]=sc.next();
			
				sc.nextLine();
			}
		}
		System.out.println("The username and password are");
		for(int i=0;i<m;i++)
		{   
			
			for(int j=0;j<n;j++)
			{   
				
				System.out.print(" "+a[i][j] +""
						+ ""
						+ "    "); //dont use println here only use print
		
			}
			System.out.println();
		}	
	}
	}


