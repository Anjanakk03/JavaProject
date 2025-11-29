package JavaPractice;

import java.util.Scanner;

public class EvenOdd {



public static void main(String [] args)
  {
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter the size of array :");
     int a=sc.nextInt();
    int [] arr=new int[a];
    int odd_Count=0;
    int even_Count=0;
    for(int i=0;i<=a;i++)
    {
       a=sc.nextInt();
       if(arr[i]%2==0)
       {
       System.out.println(arr[i]);
       even_Count++;
       }
       else
      { 
        System.out.println(arr[i]);
        odd_Count++;
     }
    }
   System.out.println("EVen count="+even_Count);
   System.out.println("Odd count="+odd_Count);

  }
}

