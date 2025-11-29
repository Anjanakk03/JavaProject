
package javaBasicPrograms12;

import java.util.Scanner;

public class BasicProgram12 
{
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the size of array : ");
    int arr=sc.nextInt();
    int [] a=new int[arr];
    System.out.print("Enter the numbers upto "+arr +" :");
    int pcount=0;
	int ncount=0;
	int zero=0;
    for(int i=0;i<arr;i++)
    {
    	a[i]=sc.nextInt();	  
    	if(a[i]>0)
        {
        pcount++;
        }
        else if(a[i]<0)
        {
            ncount++;  
        }
        else
        {
        	zero++;
        }
    }
    System.out.print("Entered numbers are : ");
    for(int i=0;i<arr;i++)
    {
    	System.out.println(a[i]);
    }  
    System.out.println("positive numbers count is "+pcount );    
    System.out.println("Negative numbers count is "+ncount);
    System.out.println("count of zero is "+zero);    
    sc.close();
	}
}


