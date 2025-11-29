package JavaPractice;

import java.util.Scanner;

public class Primepg 
{
	public static void main(String[] args)
	{
     Scanner sc=new Scanner(System.in);		
     System.out.println("Enter the limit :");
     int limit =sc.nextInt();
     int pcount=0;
     System.out.println("Enter the number upto "+limit);
     for(int j=0;j<limit;j++)
     {  
         int num=sc.nextInt();
     int count=0;
     if(num>1)
     { 
    	 for(int i=1;i<=num;i++)
    	 {
    		 if(num%i==0)
    		 {
    			 count ++;
    		 }
    	 }
        if(count==2)
        {
    	   System.out.println(num +" is prime number"); 
    	   pcount++;
        }
        else 
        {
        	System.out.println(num+" is not a prime number");
        }
     }
    else
      {
    	  System.out.println(num +" is not a prime number");
      }
   }
     System.out.println("Total primes are "+ pcount);
     sc.close();
  }
}


